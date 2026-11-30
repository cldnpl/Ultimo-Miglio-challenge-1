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

## La nostra soluzione: Tappa
Il prototipo è in [`prototipo/`](../prototipo/README.md): un'app per iPhone e una per Android. Tappa, la mascotte, dice
a che punto è una cura nuova, come la spedizione di un pacco, e ogni risposta porta al medico. Si mostra solo se gli
organizzatori lo permettono (FAQ). Il piano del giorno è in [`PLAN.md`](PLAN.md), le fonti in [`SOURCES.md`](SOURCES.md).

| Bisogno della challenge | La nostra risposta | Fonti ufficiali | Regole da presidiare |
|---|---|---|---|
| 1. Spiegare gli studi aperti e le tappe di una terapia nuova | **La tua cura:** Tappa dice a che punto è la cura in quattro passi (Studi → Europa → Italia → Disponibile), con il tempo in mesi; «Come funziona il viaggio di una cura» apre le otto fermate ufficiali e la fonte. **Avvisami quando cambia:** il passo sulla schermata di blocco (Live Activity su iPhone, Live Update su Android). **Chiedi a Tappa:** che cos'è uno studio clinico, le fasi, il placebo, il consenso, il diritto di ritirarsi | EFPIA W.A.I.T., «La ricerca siamo noi» | 2 (nessuno sponsor né marchio), 7 (nessuna idoneità), 9 |
| 2. Orientare tra studi, centri e servizi, insieme al medico | **Cosa posso fare intanto?:** il medico e tre domande da portare alla visita. **C'è una cura per…?** (iPhone): quanti studi reclutano in Italia, in quali paesi, il centro più vicino alla Regione indicata, e «se uno studio fa per te lo decide il tuo medico». **Le strade legali** in chat: legge 648/96, uso compassionevole, Fondo AIFA del 5% | ClinicalTrials.gov, AIFA | 4, 7, 8 |
| 3. Alleggerire documenti, rinnovi, viaggi | Non ancora coperto dal prototipo: si decide al briefing | — | — |
| L'obiettivo comune alle due challenge: «affidarsi sempre ai canali di vendita legali» | **«Posso comprarla online?»:** Tappa risponde che una terapia con ricetta non si compra online e porta a «Segnala ad AIFA» | Ministero della Salute, D.Lgs. 17/2014, AIFA | 4, 5, 6 (nessun sito reale accusato) |

## Le risorse utili degli organizzatori: tutte e nove, e dove le usiamo
La pagina della challenge ha un solo elenco di «Risorse utili» per le due challenge: «Consulta queste fonti per avere
dati affidabili e utili». Le usiamo tutte. Verificate il 30 novembre 2026, il rapporto EFPIA letto per intero.

| Fonte | Cosa dice (verificato) | Dove la usiamo |
|---|---|---|
| EFPIA, [Patients W.A.I.T. Indicator 2025](https://www.efpia.eu/media/mnfdwzax/efpia-patients-wait-indicator-2025.pdf) | 168 farmaci innovativi con autorizzazione centrale europea nel 2021–2024, 36 paesi, dati al 5 gennaio 2026. Il tempo va dall'autorizzazione europea alla disponibilità per i pazienti; per l'Italia è la prima data in cui il farmaco è nella lista pubblica dei rimborsi (appendice). Italia: **393 giorni** (mediana, decima su 36, p. 18) e **79%** dei farmaci disponibili (terza, p. 12). Europa: 532 giorni (mediana) e 45% dei farmaci disponibili | **La tua cura:** «In Italia di solito ci vuole poco più di un anno» e la risposta «Perché ci vuole così tanto?»; il problema nel pitch |
| EFPIA, [comunicato](https://www.efpia.eu/news-events/the-efpia-view/statements-press-releases/patients-in-europe-waiting-longer-for-new-medicines-as-inequality-grows-between-member-states/) (19 maggio 2026) | «The median time to availability is 532 days, ranging from 56 days in Germany to 1,201 days in Romania»; in Europa il 17% dei farmaci è disponibile solo con restrizioni | Il confronto europeo nel pitch |
| Il Sole 24 Ore, [«Innovative drugs: almost 400 days…»](https://en.ilsole24ore.com/art/innovative-drugs-almost-400-days-to-have-them-in-italia-and-now-the-trump-effect-is-feared-AIhr1s9C) (19 maggio 2026) e Fortune Italia, [«Farmaci innovativi, in Italia oltre un anno di attesa dopo l'ok Ue»](https://www.fortuneita.com/2026/05/20/farmaci-innovativi-italia-tempi-attesa-ue/) (20 maggio 2026) | Italia: 393 giorni (valore mediano del rapporto EFPIA); 133 farmaci su 168 disponibili (79%) | Il numero di riferimento: «circa 393 giorni» |
| [ClinicalTrials.gov](https://www.clinicaltrials.gov/) | Registro pubblico degli studi clinici di tutto il mondo. Con i dati del 27 novembre 2026: 2.228 studi interventistici che reclutano in Italia, 1.138 in Lombardia e 7 in Basilicata | **C'è una cura per…?** (ricerca dal vivo su iPhone) e la risposta su dove si trovano gli studi aperti |
| [«La ricerca siamo noi»](https://laricercasiamonoi.accademiadeipazienti.org/), Accademia del Paziente Esperto EUPATI | Campagna informativa al pubblico sulla ricerca clinica: le fasi (fase 1 con volontari sani, «tra 20 e 80»; fase 2 con pazienti, «tra 100 e 200»; fase 3 con migliaia di pazienti), il placebo, il consenso informato, il diritto di ritirarsi «in qualsiasi momento»; «Spesso sono i medici che informano i pazienti sull'esistenza di studi clinici» | **Chiedi a Tappa:** che cos'è uno studio clinico, le fasi, il placebo, il consenso, il diritto di ritirarsi, scritti da noi, con il link alla campagna |
| AIFA, [«Farmaci contraffatti: sei annunci online illeciti su dieci non vengono riconosciuti»](https://www.aifa.gov.it/-/farmaci-contraffatti-sei-annunci-online-illeciti-su-dieci-non-vengono-riconosciuti) (3 luglio 2024) | Progetto CAPSULE di Transcrime (Università Cattolica) con AIFA e Michigan State University: annunci illeciti riconosciuti «solo il 43% delle volte in Italia»; acquisti online di medicinali al 69% in un campione di utenti internet già esposti ad annunci di farmaci | Nel pitch: perché chi cerca una cura online rischia |
| AIFA, [Contrasto al crimine farmaceutico](https://www.aifa.gov.it/it/web/guest/contrasto-al-crimine-farmaceutico) | Tra i fronti, «la promozione e la vendita di medicinali attraverso siti web non autorizzati»; i casi sospetti si segnalano con il modulo apposito | **«Posso comprarla online?»:** «Segnala ad AIFA», con il link alla pagina |
| Ministero della Salute, [vendita online di medicinali senza obbligo di prescrizione](https://www.salute.gov.it/new/it/tema/farmacie/autorizzazione-alla-vendita-line/) | Online solo farmaci senza obbligo di ricetta, solo da farmacie e parafarmacie autorizzate, con il logo comune UE collegato all'elenco del Ministero | **«Posso comprarla online?»:** una terapia nuova, con ricetta, non si compra online |
| [D.Lgs. 19 febbraio 2014, n. 17](https://www.gazzettaufficiale.it/eli/id/2014/03/07/14G00027/sg) (GU n. 55 del 7/3/2014) | Attua la direttiva 2011/62/UE contro i medicinali falsificati; inserisce nel D.Lgs. 219/2006 la vendita a distanza (art. 112-quater) e le misure contro i siti illegali (art. 142-quinquies) | Il fondamento legale della risposta a **«Posso comprarla online?»** |

**Numeri da dire con precisione.**
- Il 393 è il valore **mediano** dell'Italia nel rapporto EFPIA, mentre la pagina della challenge dice «in media»: nel
  pitch diciamo «circa 393 giorni», cioè più di un anno. Misura il tempo dall'autorizzazione europea alla prima data
  nella lista pubblica dei rimborsi. L'Italia è decima su 36 paesi; la mediana europea è 532 giorni.
- Il 43% riguarda gli annunci *illeciti* riconosciuti in Italia. Il 69% è misurato su un campione di utenti internet
  già esposti ad annunci di farmaci, non su tutti gli italiani.
- I numeri del registro (2.228 studi, 7 in Basilicata, 1.138 in Lombardia) cambiano ogni giorno: si ricalcolano il
  1° dicembre e si dicono con la data.
