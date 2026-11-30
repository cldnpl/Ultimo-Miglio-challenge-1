# La challenge «Ultimo Miglio: la cura a portata di mano»

Fonte: [pagina della challenge](https://go.codemotion.com/beautiful-hack-2026/hackathon-cure-piu-veloci-e-sicure/) e
[pagina dell'evento](https://go.codemotion.com/beautiful-hack-2026/), lette il 30 novembre 2026. Le citazioni tra
virgolette sono testuali. Il nome del promotore e dei partner è omesso (regola 2).

## Il testo della challenge
> «Leggi, procedure e gare non si cambiano in una giornata. Si può cambiare, invece, il modo in cui le informazioni
> arrivano alle persone e quanto è faticoso il percorso per chi si cura.»

«Servono soluzioni capaci di:»
1. «spiegare in parole semplici gli studi clinici aperti e le tappe di una nuova terapia, a partire da registri e atti pubblici»
2. «orientare pazienti e famiglie tra studi, centri autorizzati e servizi, sempre insieme al medico»
3. «alleggerire la parte pratica della cura: documenti, rinnovi, viaggi per chi si cura lontano da casa»

Il contesto, comune alle due challenge: «In Italia servono in media 393 giorni perché un farmaco innovativo approvato in
Europa sia davvero disponibile. In quel tempo pazienti e famiglie cercano risposte da soli, quasi sempre online.»
L'obiettivo comune: «avvicinare una cura che esiste alla persona che ne ha bisogno e affidarsi sempre ai canali di
vendita legali».

## L'evento
- **1 dicembre 2026, MAXXI, Roma.** Ideato da Beautiful Minds, organizzato da Codemotion. Squadre da 3 a 5 persone.
- **Orari:** 9:00 apertura e presentazione delle challenge · **16:00 consegna dei progetti tramite form** ·
  16:00–17:00 voto della giuria · 17:00–18:00 premiazione.
- **Cosa serve:** «un prototipo funzionante da mostrare dal vivo alla giuria: slide e mockup statici non bastano»; un
  breve pitch; a fine giornata il codice «su repository pubblico (GitHub o altri) con licenza non commerciale».
- **FAQ:** si può studiare il tema prima dell'evento, ma «non puoi presentare codice o prototipi sviluppati prima».
- **Premi:** il 1° premio, Codemotion Innovation Award (5.000 € in buoni), «Assegnato da Codemotion al progetto più
  innovativo tra le due challenge»; 2° e 3° premio, un Codemotion Lifetime Pass per ogni membro della squadra.
- **Chi valuta:** «L'organizzazione dell'Hackathon, la valutazione dei progetti e l'assegnazione dei premi sono di
  esclusiva responsabilità di Codemotion e di Beautiful Minds». Il promotore sostiene l'iniziativa come partner «e non
  interviene nei processi di selezione e valutazione».

## I criteri della giuria
Dalla pagina dell'evento, senza pesi: **Attinenza alla challenge** (quanto la soluzione risponde alla sfida scelta e ne
rispetta le regole), **Impatto** (quanto risponde a un bisogno reale delle persone), **Accessibilità** (quanto è facile
da usare, anche per chi ha poca dimestichezza con il digitale), **Qualità tecnica** (solidità del prototipo, scalabilità
e uso della tecnologia), **Presentazione** (chiarezza del pitch, del video e della demo).

## Le 10 regole
Testo ufficiale integrale e cosa significa ogni regola per questo progetto: [`REGOLE-CHALLENGE.md`](../REGOLE-CHALLENGE.md).
«Le soluzioni che non rispettano queste regole non saranno valutate.»

## Come pensiamo di rispondere (proposta, da confermare dopo il briefing)
Il piano completo è in [`PLAN.md`](PLAN.md), le fonti in [`SOURCES.md`](SOURCES.md).

| Bisogno della challenge | La nostra proposta | Fonti ufficiali | Regole da presidiare |
|---|---|---|---|
| 1. Spiegare gli studi aperti e le tappe di una terapia nuova | **Studi vicino a te:** gli studi che reclutano in Italia, in italiano semplice, per malattia scelta e distanza; ogni frase rimanda alla riga del registro da cui viene. **La strada di una cura:** le tappe ufficiali (studi, EMA, Commissione europea, AIFA, Gazzetta Ufficiale, Regione, centro) come una linea della metropolitana, con la data e l'atto di ogni fermata | ClinicalTrials.gov, CTIS, EMA, AIFA, Gazzetta Ufficiale | 2 (nessuno sponsor né marchio), 7 (nessuna idoneità), 9 |
| 2. Orientare tra studi, centri e servizi, insieme al medico | **La scheda per il medico:** una pagina con un QR che porta al medico gli studi scelti, i codici ufficiali, i criteri originali e le domande della persona. **Cosa puoi fare intanto, con il medico:** le strade legali (studio clinico, uso compassionevole, legge 648/96, Fondo AIFA del 5%) | AIFA, registri degli studi | 4, 7, 8 |
| 3. Alleggerire documenti, rinnovi, viaggi | **Pratiche e viaggi:** da un documento sintetico si leggono solo le date e i campi amministrativi, per il promemoria del rinnovo nel calendario; per chi si cura lontano da casa, cosa portare e i diritti di chi accompagna, con i link ufficiali | Fonti normative pubbliche, OpenStreetMap | 7 (nessun dato clinico letto), 10 (solo dati sintetici) |

## Le risorse utili degli organizzatori per questa challenge
| Fonte | Cosa dice (verificato) | Dove la usiamo |
|---|---|---|
| EFPIA, [Patients W.A.I.T. Indicator 2025](https://www.efpia.eu/media/mnfdwzax/efpia-patients-wait-indicator-2025.pdf) e [comunicato](https://www.efpia.eu/news-events/the-efpia-view/statements-press-releases/patients-in-europe-waiting-longer-for-new-medicines-as-inequality-grows-between-member-states/) (19 maggio 2026) | 168 farmaci innovativi autorizzati nel 2021–2024 in 36 paesi; mediana europea 532 giorni (da 56 in Germania a 1.201 in Romania) | Il problema, nel pitch |
| Il Sole 24 Ore, [«Innovative drugs: almost 400 days…»](https://en.ilsole24ore.com/art/innovative-drugs-almost-400-days-to-have-them-in-italia-and-now-the-trump-effect-is-feared-AIhr1s9C) (19 maggio 2026) e Fortune Italia, [«Farmaci innovativi, in Italia oltre un anno di attesa dopo l'ok Ue»](https://www.fortuneita.com/2026/05/20/farmaci-innovativi-italia-tempi-attesa-ue/) (20 maggio 2026) | Italia: 393 giorni (valore mediano del rapporto EFPIA); 133 farmaci su 168 disponibili (79%) | Il dato delle attese e la «strada di una cura» |
| [ClinicalTrials.gov](https://www.clinicaltrials.gov/) | Registro pubblico degli studi clinici di tutto il mondo | La fonte principale degli studi che reclutano in Italia |
| [«La ricerca siamo noi»](https://laricercasiamonoi.accademiadeipazienti.org/), Accademia del Paziente Esperto EUPATI | Campagna per la partecipazione consapevole e informata agli studi clinici | Le spiegazioni su che cos'è uno studio |

**Numeri da dire con precisione.** Il 393 è un valore mediano del rapporto EFPIA, mentre la pagina della challenge dice
«in media»: nel pitch diciamo «circa 393 giorni».
