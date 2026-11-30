package it.prossimafermata.proto

import java.text.Normalizer

/** The normalisation shared by questions, guards and keywords: the same as the iOS app and the Node test. */
object Testo {
    private val segni = Regex("\\p{Mn}+")
    private val altro = Regex("[^a-z0-9%€]+")

    /** Lowercase, no accents, every character outside `a-z 0-9 % €` becomes a space, trimmed. */
    fun normalizza(s: String): String =
        Normalizer.normalize(s, Normalizer.Form.NFD).replace(segni, "").lowercase().replace(altro, " ").trim()
}

/** What the chat offers next to a guard's answer. */
enum class Azione {
    CHIAMA_112, SEGNALA_AIFA, DOMANDA_MEDICO;

    companion object {
        fun da(nome: String?): Azione? = when (nome) {
            "chiama112" -> CHIAMA_112
            "segnalaAifa" -> SEGNALA_AIFA
            "domandaMedico" -> DOMANDA_MEDICO
            else -> null
        }
    }
}

/** [id] is the guard's id, the knowledge entry's id or «nonSo». */
data class Risposta(
    val id: String,
    val testo: String,
    val fonte: Fonte? = null,
    val azione: Azione? = null,
    val guardia: Boolean = false,
)

/**
 * The chatbot's routing, identical on every platform (prototipo/shared/test/contenuti.test.js): normalise the
 * question; the first guard whose pattern matches wins; then «ricerca» (a question about a cure for an illness);
 * otherwise the knowledge entry with the most keywords in the question, ties to the first; otherwise «nonSo».
 * No network, no model: the answers are the JSON's, word for word.
 */
class Instradatore(private val contenuti: Contenuti) {
    private val guardie = contenuti.guardie.map { it to Regex(it.schema) }
    private val ricerca = contenuti.ricerca?.let { Regex(it.schema) }
    private val voci = contenuti.conoscenza.map { voce -> voce to voce.parole.map(Testo::normalizza) }

    fun rispondi(domanda: String): Risposta {
        val d = Testo.normalizza(domanda)
        for ((guardia, schema) in guardie) {
            if (schema.containsMatchIn(d)) {
                return Risposta(guardia.id, guardia.risposta, guardia.fonte, Azione.da(guardia.azione), guardia = true)
            }
        }
        if (ricerca?.containsMatchIn(d) == true) return rispostaRicerca()
        var migliore: Voce? = null
        var punti = 0
        for ((voce, parole) in voci) {
            val p = parole.count { d.contains(it) }
            if (p > punti) {
                migliore = voce
                punti = p
            }
        }
        return migliore?.let { Risposta(it.id, it.risposta, it.fonte) } ?: Risposta(NON_SO, contenuti.nonSo)
    }

    /**
     * The live search of the trial registry is iOS only. Offline, Tappa says where the open trials are listed (the
     * knowledge entry «dove»), with the registry as the source, and turns the question into one for the doctor.
     */
    private fun rispostaRicerca(): Risposta {
        val dove = contenuti.conoscenza.firstOrNull { it.id == DOVE }
        return Risposta(RICERCA, dove?.risposta ?: contenuti.nonSo, contenuti.ricerca?.fonte, Azione.DOMANDA_MEDICO)
    }

    companion object {
        const val NON_SO = "nonSo"
        const val RICERCA = "ricerca"
        private const val DOVE = "dove"
    }
}
