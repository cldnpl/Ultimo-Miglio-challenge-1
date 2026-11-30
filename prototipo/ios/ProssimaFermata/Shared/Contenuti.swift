import Foundation

// The shared content (prototipo/shared/contenuti.json): one source of truth for iOS, Android and the Node tests.
struct Fonte: Codable, Hashable { let nome: String; let url: String }
struct TappaInfo: Codable, Hashable { let id: String; let breve: String; let titolo: String; let testo: String; let umore: String }
struct Esempio: Codable { let principioAttivo: String; let etichetta: String; let okEuropeo: String; let passo: Int }
struct PassoInfo: Codable, Hashable { let id: String; let breve: String; let titolo: String; let frase: String; let umore: String; let tappe: [String] }
struct Intanto: Codable { let titolo: String; let testo: String; let domande: [String] }
struct Ricerca: Codable {
    let schema, nessuno, allargo, italia, estero, vicino, vicinoZona, chiediRegione, chiusura, privacy, nonCapito, errore: String
    let fonte: Fonte
}
struct Guardia: Codable { let id: String; let schema: String; let risposta: String; let azione: String?; let fonte: Fonte? }
struct Voce: Codable { let id: String; let parole: [String]; let risposta: String; let fonte: Fonte? }
struct Prova: Codable { let domanda: String; let atteso: String }
struct Mascotte: Codable { let nome: String; let saluto: String }
struct Riferimento: Codable { let giorni: Int; let testo: String; let dettaglio: String; let fonte: Fonte }

struct Contenuti: Codable {
    let app: String
    let avvertenza: String
    let mascotte: Mascotte
    let riferimento: Riferimento
    let tappe: [TappaInfo]
    let esempio: Esempio
    let passi: [PassoInfo]
    let tempo: String
    let intanto: Intanto
    let dettagliTitolo: String
    let guardie: [Guardia]
    let ricerca: Ricerca
    let vietate: String
    let conoscenza: [Voce]
    let nonSo: String
    let suggerimenti: [String]
    let prove: [Prova]

    static let shared: Contenuti = {
        guard let url = Bundle.main.url(forResource: "contenuti", withExtension: "json"),
              let data = try? Data(contentsOf: url),
              let contenuti = try? JSONDecoder().decode(Contenuti.self, from: data)
        else { fatalError("contenuti.json missing or invalid in \(Bundle.main.bundlePath)") }
        return contenuti
    }()

    func tappa(_ indice: Int) -> TappaInfo { tappe[min(max(indice, 0), tappe.count - 1)] }
    func passo(_ indice: Int) -> PassoInfo { passi[min(max(indice, 0), passi.count - 1)] }

    /// The first official stop of a step: the details list highlights it.
    func primaTappa(delPasso indice: Int) -> Int {
        tappe.firstIndex { $0.id == passo(indice).tappe.first } ?? 0
    }

    /// «7 mesi», «1 mese», «meno di un mese»: people read months, not days.
    static func mesi(daGiorni giorni: Int) -> String {
        let mesi = Int((Double(giorni) / 30.44).rounded())
        switch mesi {
        case ..<1: return "meno di un mese"
        case 1: return "1 mese"
        default: return "\(mesi) mesi"
        }
    }

    func fraseTempo(oggi: Date = .now) -> String {
        tempo.replacingOccurrences(of: "{mesi}", with: Self.mesi(daGiorni: giorniDallOkEuropeo(oggi: oggi)))
    }

    /// Days from the example's European approval to today, in Rome's calendar.
    func giorniDallOkEuropeo(oggi: Date = .now) -> Int {
        var calendario = Calendar(identifier: .gregorian)
        calendario.timeZone = TimeZone(identifier: "Europe/Rome") ?? .current
        let formato = DateFormatter()
        formato.calendar = calendario
        formato.timeZone = calendario.timeZone
        formato.locale = Locale(identifier: "en_US_POSIX")
        formato.dateFormat = "yyyy-MM-dd"
        guard let inizio = formato.date(from: esempio.okEuropeo) else { return 0 }
        let giorni = calendario.dateComponents([.day], from: calendario.startOfDay(for: inizio), to: calendario.startOfDay(for: oggi)).day
        return max(0, giorni ?? 0)
    }
}

enum Testo {
    /// Same normalisation as Node and Kotlin: lowercase, no accents, everything outside a-z 0-9 % € becomes a space.
    static func normalizza(_ s: String) -> String {
        let senzaAccenti = s.folding(options: [.diacriticInsensitive, .caseInsensitive], locale: Locale(identifier: "it_IT")).lowercased()
        return senzaAccenti
            .replacingOccurrences(of: "[^a-z0-9%€]+", with: " ", options: .regularExpression)
            .trimmingCharacters(in: .whitespaces)
    }
}
