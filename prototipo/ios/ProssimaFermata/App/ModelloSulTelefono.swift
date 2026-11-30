import Foundation
#if canImport(FoundationModels)
import FoundationModels
#endif

/// What the person is asking about, understood on the phone: the illness in their words and in the registries' English.
struct MalattiaCapita { let malattia: String; let inglese: String; let ingleseGenerale: String; let italianoGenerale: String }

#if canImport(FoundationModels)
@available(iOS 26.0, *)
@Generable
struct MalattiaCercata {
    @Guide(description: "Il nome della malattia o del disturbo, in italiano, come lo ha scritto la persona")
    var malattia: String
    @Guide(description: "Il termine medico inglese standard (MeSH) usato da ClinicalTrials.gov, per esempio multiple sclerosis, migraine disorders, cystic fibrosis")
    var inglese: String
    @Guide(description: "Una categoria medica più generale, in inglese, per allargare la ricerca")
    var ingleseGenerale: String
    @Guide(description: "La stessa categoria più generale, in italiano semplice")
    var italianoGenerale: String
}
#endif

/// The on-device language model (Apple Intelligence, iOS 26 or later). It only rephrases a note from the knowledge
/// base; the guards and the checks in Chatbot decide what can be shown. Without the model the note itself is shown.
enum ModelloSulTelefono {
    static var disponibile: Bool {
        #if canImport(FoundationModels)
        if #available(iOS 26.0, *) {
            if case .available = SystemLanguageModel.default.availability { return true }
        }
        #endif
        return false
    }

    /// Only extracts the illness's name (no advice, no diagnosis): the registry search uses it, nothing else.
    static func capisci(domanda: String) async -> MalattiaCapita? {
        #if canImport(FoundationModels)
        if #available(iOS 26.0, *), disponibile {
            let istruzioni = "Leggi la domanda e indica solo di quale malattia o disturbo parla. Non dare consigli, non fare diagnosi, non nominare farmaci né aziende."
            do {
                let sessione = LanguageModelSession(instructions: istruzioni)
                let risposta = try await sessione.respond(to: domanda, generating: MalattiaCercata.self)
                let c = risposta.content
                return MalattiaCapita(malattia: c.malattia, inglese: c.inglese, ingleseGenerale: c.ingleseGenerale, italianoGenerale: c.italianoGenerale)
            } catch {
                return nil
            }
        }
        #endif
        return nil
    }

    static func riformula(domanda: String, nota: String) async -> String? {
        #if canImport(FoundationModels)
        if #available(iOS 26.0, *) {
            let istruzioni = """
            Sei Tappa, la mascotte di un'app pubblica e gratuita che spiega la strada di una cura e gli studi clinici. \
            Rispondi in italiano semplice, con al massimo tre frasi brevi, usando solo le informazioni della NOTA. \
            Non fare diagnosi, non dire se una persona può entrare in uno studio, non consigliare farmaci, dosi o cambi \
            di terapia, non nominare aziende né marchi, non scrivere numeri che non sono nella NOTA. \
            Se la NOTA non basta, di' che non lo sai e suggerisci di chiedere al medico.
            """
            do {
                let sessione = LanguageModelSession(instructions: istruzioni)
                let risposta = try await sessione.respond(to: "NOTA: \(nota)\n\nDOMANDA: \(domanda)")
                return risposta.content.trimmingCharacters(in: .whitespacesAndNewlines)
            } catch {
                return nil
            }
        }
        #endif
        return nil
    }
}
