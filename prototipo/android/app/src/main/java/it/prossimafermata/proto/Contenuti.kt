package it.prossimafermata.proto

import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json

/**
 * The content shared with the iOS prototype: prototipo/shared/contenuti.json, copied into the assets at build time.
 * Field names follow the JSON; fields this app doesn't use are ignored.
 */
@Serializable
data class Contenuti(
    val avvertenza: String,
    val mascotte: DatiMascotte,
    val esempio: Esempio,
    val passi: List<Passo>,
    val tempo: String,
    val riferimento: Riferimento,
    val intanto: Intanto,
    val dettagliTitolo: String,
    val tappe: List<Fermata>,
    val guardie: List<Guardia>,
    val ricerca: Ricerca? = null,
    val vietate: String,
    val conoscenza: List<Voce>,
    val nonSo: String,
    val suggerimenti: List<String>,
    val prove: List<Prova> = emptyList(),
) {
    companion object {
        private val json = Json { ignoreUnknownKeys = true }
        fun da(testo: String): Contenuti = json.decodeFromString<Contenuti>(testo)
    }
}

@Serializable data class Fonte(val nome: String, val url: String)

@Serializable data class DatiMascotte(val nome: String, val saluto: String)

/** The simulated therapy: invented name and dates, [passo] is the step it starts from. */
@Serializable data class Esempio(val principioAttivo: String, val etichetta: String, val okEuropeo: String, val passo: Int)

/** One of the four steps on the main screen, like a parcel tracker; [tappe] are the official stops it groups. */
@Serializable data class Passo(
    val id: String,
    val breve: String,
    val titolo: String,
    val umore: String,
    val tappe: List<String>,
    val frase: String,
)

@Serializable data class Riferimento(val giorni: Int, val testo: String, val dettaglio: String, val fonte: Fonte)

@Serializable data class Intanto(val titolo: String, val testo: String, val domande: List<String>)

/** One of the eight official stops, shown in «Come funziona il viaggio di una cura». */
@Serializable data class Fermata(val id: String, val breve: String, val titolo: String, val testo: String, val umore: String)

@Serializable data class Guardia(
    val id: String,
    val schema: String,
    val risposta: String,
    val azione: String? = null,
    val fonte: Fonte? = null,
)

/**
 * «C'è una cura per…?»: on iOS a search of the public trial registry. This app never uses the network, so it only
 * needs the pattern (to route like the other platforms) and the registry as the source; the templates are ignored.
 */
@Serializable data class Ricerca(val schema: String, val fonte: Fonte)

@Serializable data class Voce(val id: String, val parole: List<String>, val risposta: String, val fonte: Fonte? = null)

@Serializable data class Prova(val domanda: String, val atteso: String)
