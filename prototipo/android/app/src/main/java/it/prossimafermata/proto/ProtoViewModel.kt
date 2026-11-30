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

enum class Schermata { CURA, CHAT }

sealed interface Messaggio {
    data class DallaPersona(val testo: String) : Messaggio
    data class DaTappa(val risposta: Risposta, val domanda: String) : Messaggio
}

/** The app's state. Only the step and «avvisami» are saved, on the device; the chat is never stored. */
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

    fun chiedi(domanda: String) {
        val q = domanda.trim()
        if (q.isEmpty()) return
        messaggi += Messaggio.DallaPersona(q)
        messaggi += Messaggio.DaTappa(instradatore.rispondi(q), q)
    }

    private companion object {
        const val PASSO = "passo"
        const val AVVISI = "avvisi"
    }
}
