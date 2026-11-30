package it.prossimafermata.proto

import android.app.Application
import android.content.Context
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.core.content.edit
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

enum class Schermata { CURA, CHAT }

sealed interface Messaggio {
    data class DallaPersona(val testo: String) : Messaggio
    data class DaTappa(val risposta: Risposta, val domanda: String) : Messaggio
}

/** The app's state. The step, «avvisami» and the onboarding profile are saved, on the device only; the chat never. */
class ProtoViewModel(app: Application) : AndroidViewModel(app) {
    val contenuti: Contenuti = app.assets.open("contenuti.json").bufferedReader().use { Contenuti.da(it.readText()) }
    val viaggio = Viaggio(contenuti)
    private val instradatore = Instradatore(contenuti)
    private val prefs = app.getSharedPreferences("prossima_fermata", Context.MODE_PRIVATE)

    var passo by mutableIntStateOf(prefs.getInt(PASSO, contenuti.esempio.passo).coerceIn(0, viaggio.ultimoPasso))
        private set

    /** Following in the notifications: kept across launches as long as the notification is still there. */
    var avvisi by mutableStateOf(prefs.getBoolean(AVVISI, false) && LiveUpdate.attivo(app))
        private set

    var schermata by mutableStateOf(Schermata.CURA)
    var intantoAperto by mutableStateOf(false)
    var dettagliAperti by mutableStateOf(false)
    val messaggi = mutableStateListOf<Messaggio>()

    private val archivio = ArchivioProfilo(object : Deposito {
        private val p = app.getSharedPreferences("profilo", Context.MODE_PRIVATE)
        override fun leggi(chiave: String) = p.getString(chiave, null)
        override fun scrivi(chiave: String, valore: String?) = p.edit { if (valore == null) remove(chiave) else putString(chiave, valore) }
    })

    /** The onboarding's answers, on this phone only; null until the onboarding is done (then it opens first). */
    var profilo by mutableStateOf(archivio.carica())
        private set
    /** «Testo grande» (fonts × 1.3): off until the settings screen exists; the onboarding no longer asks it. */
    var testoGrande by mutableStateOf(false)

    /** Answers to play automatically (launch extra `onboardingDemo`), for screenshots. */
    var onboardingDemo by mutableStateOf<Profilo?>(null)
        private set

    /** Changes at every reset, so the onboarding restarts from its first line. */
    var onboardingVolta by mutableIntStateOf(0)
        private set

    val mostraOnboarding: Boolean get() = profilo == null && contenuti.onboarding != null

    fun rifaiOnboarding(demo: Profilo? = null) {
        archivio.azzera()
        perTe = null
        dove = null
        cure = null
        perTeDi = null
        profilo = null
        testoGrande = false
        onboardingDemo = demo
        onboardingVolta++
    }

    fun concludiOnboarding(p: Profilo) {
        archivio.salva(p)
        profilo = p
        onboardingDemo = null
        schermata = Schermata.CURA
    }

    fun valutaMalattia(testo: String) =
        Onboarding.valutaMalattia(testo, instradatore, contenuti.onboarding?.sintomi.orEmpty())

    fun avvisami(attivi: Boolean) {
        if (attivi) LiveUpdate.mostra(getApplication(), contenuti, viaggio, passo, avvisa = false)
        else LiveUpdate.togli(getApplication())
        avvisi = attivi
        prefs.edit { putBoolean(AVVISI, attivi) }
    }

    fun vaiAlPasso(nuovo: Int) {
        val p = nuovo.coerceIn(0, viaggio.ultimoPasso)
        if (p == passo) return
        passo = p
        prefs.edit { putInt(PASSO, p) }
        if (avvisi) LiveUpdate.mostra(getApplication(), contenuti, viaggio, p, avvisa = true)
    }

    fun passoSuccessivo() = vaiAlPasso(viaggio.prossimo(passo))

    fun ricomincia() = vaiAlPasso(contenuti.esempio.passo)

    /** Gemini Nano's status, asked once at launch; the model is used only when DISPONIBILE. */
    var statoModello by mutableStateOf(ModelloSulTelefono.Stato.NON_DISPONIBILE)
        private set
    val modelloDisponibile: Boolean get() = statoModello == ModelloSulTelefono.Stato.DISPONIBILE

    /** Tappa is searching the registry or rephrasing: the chat shows «…» and waits. */
    var pensando by mutableStateOf(false)
        private set

    init {
        viewModelScope.launch { statoModello = ModelloSulTelefono.controlla() }
    }

    /**
     * The guards answer first and the model never sees those questions. «C'è una cura per…?» searches the registry;
     * a knowledge answer is rephrased by the model when it is there, and shown only if it passes [Malattia.ammessa].
     */
    fun chiedi(domanda: String) {
        val q = domanda.trim()
        if (q.isEmpty() || pensando) return
        messaggi += Messaggio.DallaPersona(q)
        val r = instradatore.rispondi(q)
        val ai = contenuti.ai
        when {
            r.guardia -> messaggi += Messaggio.DaTappa(r, q)
            r.id == Instradatore.RICERCA -> lavora(q) {
                val capita = ModelloSulTelefono.capisciConRiserva(q, q, contenuti)
                Ricerche.rispostaChat(q, contenuti, capita, Registro::cerca)
            }
            r.id != Instradatore.NON_SO && ai != null && modelloDisponibile -> lavora(q) {
                val nuova = ModelloSulTelefono.riformula(q, r.testo, ai)
                if (nuova != null && Malattia.ammessa(nuova, r.testo, contenuti.vietate)) r.copy(testo = nuova, daModello = true) else r
            }
            else -> messaggi += Messaggio.DaTappa(r, q)
        }
    }

    private fun lavora(domanda: String, risposta: suspend () -> Risposta) {
        pensando = true
        viewModelScope.launch {
            try {
                messaggi += Messaggio.DaTappa(risposta(), domanda)
            } finally {
                pensando = false
            }
        }
    }

    /** The onboarding's illness step: the model (with `ai.prefissoMalattia`), or the dictionary on the words as typed. */
    suspend fun capisciMalattia(testo: String): MalattiaCapita? =
        ModelloSulTelefono.capisciConRiserva(contenuti.ai?.prefissoMalattia.orEmpty() + testo, testo, contenuti)

    /** The «Per te» card's search, kept here so it runs once per profile, not at every recomposition. */
    var perTe by mutableStateOf<Ricerche.PerTeEsito?>(null)
        private set
    var perTeCarica by mutableStateOf(false)
        private set
    private var perTeDi: Profilo? = null

    /** «Dove ci si cura in Italia», from the Ministry's open data, whenever the profile has an illness. */
    var dove by mutableStateOf<SezioneDove?>(null)
        private set

    /** «Cure autorizzate»: counts from EMA and AIFA on the profile's English term, never a medicine's name. */
    var cure by mutableStateOf<SezioneCure?>(null)
        private set

    private val trattamenti: Trattamenti by lazy {
        getApplication<Application>().assets.open("trattamenti.json").bufferedReader().use { Trattamenti.da(it.readText()) }
    }

    private suspend fun calcolaCure(p: Profilo) {
        val t = contenuti.trattamenti ?: return
        val malattia = p.malattia ?: return
        cure = withContext(Dispatchers.Default) {
            SezioneCure(t.titolo, trattamenti.testo(p.malattiaInglese, malattia, t), t.limite, t.fonti)
        }
    }

    private val reparti: Reparti by lazy {
        getApplication<Application>().assets.open("reparti.json").bufferedReader().use { Reparti.da(it.readText()) }
    }

    fun caricaPerTe() {
        val p = profilo ?: return
        val malattia = p.malattia
        val t = contenuti.onboarding?.perTe ?: return
        val r = contenuti.ricerca ?: return
        if (malattia == null || p == perTeDi || perTeCarica) return
        perTeCarica = true
        viewModelScope.launch {
            try {
                dove = withContext(Dispatchers.Default) { Dove.sezione(malattia, p.regione, contenuti, reparti) }
                // The English term from the profile, the model or the dictionary; otherwise the name as written.
                val trovato = p.malattiaInglese ?: capisciMalattia(malattia)?.inglese?.takeIf { it.isNotBlank() }
                val termine = trovato ?: Malattia.soloNome(malattia).takeIf { it.isNotBlank() }
                if (termine == null) {
                    perTe = Ricerche.PerTeEsito(t.senzaTermine, emptyList())
                } else {
                    val esito = Ricerche.perTe(p, termine, t, r, Registro::cerca)
                    perTe = esito
                    // Saved only if it is a real term: from the model or the dictionary, or a written name with studies.
                    val daSalvare = if (trovato != null) trovato else termine.takeIf { esito.totale > 0 }
                    if (daSalvare != null && p.malattiaInglese == null && !esito.errore) {
                        val aggiornato = p.copy(malattiaInglese = daSalvare)
                        archivio.salva(aggiornato)
                        profilo = aggiornato
                    }
                }
                profilo?.let { calcolaCure(it) }
                perTeDi = profilo
            } finally {
                perTeCarica = false
            }
        }
    }

    private companion object {
        const val PASSO = "passo"
        const val AVVISI = "avvisi"
    }
}
