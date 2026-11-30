import SwiftUI

@main
struct ProssimaFermataApp: App {
    @StateObject private var live = ControlloLive()
    @StateObject private var chatbot = Chatbot()
    @StateObject private var profili = ProfiloStore()

    var body: some Scene {
        WindowGroup {
            RadiceView()
                .environmentObject(live)
                .environmentObject(chatbot)
                .environmentObject(profili)
        }
    }
}

struct RadiceView: View {
    @EnvironmentObject private var live: ControlloLive
    @EnvironmentObject private var chatbot: Chatbot
    @EnvironmentObject private var profili: ProfiloStore
    @State private var scheda = UserDefaults.standard.string(forKey: "schermata") ?? "strada"

    var body: some View {
        TabView(selection: $scheda) {
            StradaView()
                .tabItem { Label("La tua cura", systemImage: "tram.fill") }
                .tag("strada")
            ChatView()
                .tabItem { Label("Domande", systemImage: "bubble.left.and.bubble.right.fill") }
                .tag("chat")
        }
        .tint(.tappaCorpo)
        // The system's text size always applies, up to the largest accessibility sizes; «testo grande» only raises the floor.
        .dynamicTypeSize(profili.profilo.testoGrande ? .xxxLarge ... .accessibility5 : .xSmall ... .accessibility5)
        .fullScreenCover(isPresented: Binding(get: { !profili.profilo.completato }, set: { _ in })) {
            OnboardingView()
                .environmentObject(profili)
        }
        .task { await argomentiDiAvvio() }
    }

    /// Launch arguments for demos and checks: -avviaLive YES, -avanzaDopo 6, -domanda "…", -autotest YES.
    private func argomentiDiAvvio() async {
        let d = UserDefaults.standard
        if d.bool(forKey: "autotest") {
            let errori = chatbot.autotest()
            let esito = "AUTOTEST \(chatbot.contenuti.prove.count - errori.count)/\(chatbot.contenuti.prove.count)\n" + errori.joined(separator: "\n")
            if let cartella = FileManager.default.urls(for: .documentDirectory, in: .userDomainMask).first {
                try? esito.write(to: cartella.appendingPathComponent("autotest.txt"), atomically: true, encoding: .utf8)
            }
            print(esito)
        }
        if d.bool(forKey: "avviaLive") { await live.avvia() }
        let secondi = d.double(forKey: "avanzaDopo")
        if secondi > 0 { live.prossimoPasso(traSecondi: secondi) }
        if let domanda = d.string(forKey: "domanda"), !domanda.isEmpty { chatbot.chiedi(domanda) }
    }
}

/// On every screen: Tappa is not a doctor; the doctor or the pharmacist; 112 in an emergency (rule 8).
struct Avvertenza: View {
    var compatta = false

    var body: some View {
        let chiama = URL(string: "tel:112")
        if compatta {
            HStack(alignment: .firstTextBaseline, spacing: 6) {
                Text("Tappa non è un medico: per ogni dubbio chiedi al medico o al farmacista.")
                    .font(.caption)
                    .foregroundStyle(.secondary)
                if let chiama { Link("Emergenza: 112", destination: chiama).font(.caption.bold()).foregroundStyle(.red) }
            }
            .frame(maxWidth: .infinity, alignment: .leading)
        } else {
            VStack(alignment: .leading, spacing: 6) {
                Label(Contenuti.shared.avvertenza, systemImage: "stethoscope")
                    .font(.footnote)
                    .foregroundStyle(.secondary)
                if let chiama {
                    Link(destination: chiama) { Label("Chiama il 112", systemImage: "phone.fill") }
                        .font(.footnote.bold())
                        .foregroundStyle(.red)
                }
            }
            .frame(maxWidth: .infinity, alignment: .leading)
        }
    }
}
