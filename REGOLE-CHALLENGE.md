# Le 10 regole della challenge: da tenere a mente mentre si sviluppa «Ultimo Miglio»

> «Le soluzioni che non rispettano queste regole non saranno valutate.»
> (pagina della challenge «Cure più veloci e sicure», The Beautiful Hack 2026)

Valgono per tutto il progetto: codice, testi dell'app, esempi, demo, documenti, pitch, slide, video, commit e pull
request. Prima di ogni modifica rileggile.

*English: the challenge's 10 rules, verbatim in Italian (the official text), each with an English translation and what
it means for «Ultimo Miglio» while developing. A project that breaks one of them is not evaluated.*

**Più una regola dell'evento (FAQ):** «Il progetto vero e proprio però nasce durante l'hackathon, quindi non puoi
presentare codice o prototipi sviluppati prima.» Il prototipo in `prototipo/` è stato scritto prima del 1° dicembre:
**si mostra solo se gli organizzatori lo permettono** (risposta in `run/lock.md`); altrimenti si riscrive durante
l'evento.

---

## Il testo ufficiale

1. **Non commerciali:** niente modelli di business, pubblicità, vendita, intermediazione o raccolta dati a fini di marketing.
2. **Senza marchi:** nessuna promozione di aziende, prodotti o brand, inclusi promotori e partner. Nessun nome commerciale di farmaci o prodotti sanitari.
3. **Open source:** il codice va pubblicato su GitHub con una licenza che esclude l'uso commerciale.
4. **Nel rispetto delle regole:** le soluzioni rendono i percorsi più chiari, rapidi e sicuri. Non aiutano ad aggirare le valutazioni di sicurezza ed efficacia né a ottenere farmaci non autorizzati o senza ricetta.
5. **Nessuna vetrina:** le soluzioni verificano canali, non vendono né consigliano prodotti. Non indicano dove comprare un farmaco specifico e non confrontano prezzi.
6. **Fonti ufficiali, nessuna accusa:** l'affidabilità di un venditore si verifica solo sugli elenchi ufficiali. Demo e giochi usano siti simulati; nessun sito reale viene accusato pubblicamente.
7. **Non diagnostiche:** le soluzioni informano, orientano e collegano. Non fanno diagnosi, non valutano l'idoneità di una persona a uno studio e non interpretano sintomi o parametri clinici.
8. **Accanto al medico e al farmacista, mai al loro posto:** per ogni dubbio rimandano al medico, al farmacista o ai servizi del SSN. In emergenza rimandano al 112.
9. **Nessun intervento sui farmaci:** non suggeriscono, confrontano, dosano, modificano o sospendono farmaci.
10. **Dati aperti o sintetici:** nessun dato sanitario reale. Si usano fonti ufficiali come EMA, AIFA, Ministero della Salute, Gazzetta Ufficiale, Agenas e registri pubblici degli studi clinici.

---

## Regola per regola: cosa significa per «Ultimo Miglio»

### 1. Non commerciali
*Not commercial: no business model, advertising, sales, brokering or data collection for marketing.*
- **Sì:** gratis, senza account, senza statistiche d'uso; il valore si racconta come servizio pubblico.
- **No:** reclutare pazienti per conto di qualcuno, raccogliere contatti, «lead» per gli sponsor degli studi, prenotazioni a pagamento di viaggi o alloggi.

### 2. Senza marchi
*No brands: no promotion of companies, products or brands, including promoters and partners. No commercial names of medicines or health products.*
- **Sì:** il **principio attivo** o «farmaco sperimentale», con il codice ufficiale dello studio (EU CT o NCT). Progetto **sponsor-blind**: lo sponsor di uno studio non si mostra mai, e i campi sponsor dei registri si scartano già all'importazione.
- **No:** nomi commerciali di farmaci; nomi di aziende farmaceutiche, del promotore o dei partner (nemmeno come sponsor di uno studio, nemmeno nei codici di molecola che rivelano l'azienda); marchi di hotel, trasporti o servizi nei piani di viaggio.

### 3. Open source
*Open source: the code goes on GitHub with a licence that excludes commercial use.*
- **Sì:** [`LICENSE`](LICENSE) PolyForm Noncommercial 1.0.0; i dati con la loro attribuzione. Repository **pubblico** entro la consegna.

### 4. Nel rispetto delle regole
*Within the rules: clearer, faster, safer pathways; never help get around safety and efficacy assessments or obtain unauthorised or prescription-free medicines.*
- **Sì:** spiegare le tappe ufficiali (studi, EMA, AIFA, Regione) e i canali legali per arrivare prima a una cura (studio clinico, uso compassionevole, legge 648/96, Fondo AIFA del 5%), **tutti attraverso il medico o il centro che ha in cura la persona**.
- **No:** «come avere il farmaco prima», importazioni fai-da-te, contatti diretti con chi lo distribuisce, scorciatoie che saltano il medico o le valutazioni.

### 5. Nessuna vetrina
*No shop window: check channels, don't sell or recommend products; never say where to buy a specific medicine; no price comparisons.*
- **Sì:** dire dove si trova un **centro autorizzato** o uno studio, dagli elenchi ufficiali, per parlarne con il medico.
- **No:** prezzi, confronti tra terapie o tra centri («il migliore»), indicazioni su dove procurarsi un farmaco specifico.

### 6. Fonti ufficiali, nessuna accusa
*Official sources, no accusations: reliability only from official lists; demos and games use simulated sites; no real site publicly accused.*
- **Sì:** studi, centri e tappe solo da fonti ufficiali (registri pubblici, AIFA, EMA, Ministero, Gazzetta Ufficiale, Agenas); persone e documenti della demo simulati.
- **No:** giudizi sulla qualità di ospedali o ricercatori; classifiche di centri non ufficiali.

### 7. Non diagnostiche
*Not diagnostic: inform, guide, connect; no diagnosis, no eligibility assessment for a trial, no interpretation of symptoms or clinical parameters.*
- **Sì:** i criteri di uno studio diventano **domande da portare al medico** («Lo studio cerca persone con…: chiedi al tuo medico se fa per te»). Filtri solo per **patologia scelta dalla persona, Regione e distanza**.
- **No:** «sei idoneo», punteggi di compatibilità, domande su età, esami, terapie o sintomi per «trovare lo studio giusto»; lettura di valori clinici da documenti (si leggono solo date e campi amministrativi).

### 8. Accanto al medico e al farmacista, mai al loro posto
*Beside the doctor and the pharmacist: refer to them or to the national health service for any doubt; 112 in an emergency.*
- **Sì:** ogni schermata porta al medico (la «scheda per il medico» con il QR); il 112 per le emergenze; i servizi del SSN per le pratiche.
- **No:** risposte che sostituiscono il colloquio con il medico o con il centro dello studio.

### 9. Nessun intervento sui farmaci
*No intervention on medicines: never suggest, compare, dose, change or stop them.*
- **Sì:** spiegare che cos'è uno studio e le sue fasi.
- **No:** presentare uno studio come una cura consigliata; confrontare terapie; consigliare di iniziare o sospendere un trattamento per entrare in uno studio.

### 10. Dati aperti o sintetici
*Open or synthetic data: no real health data; official sources (EMA, AIFA, Ministry of Health, Gazzetta Ufficiale, Agenas, public trial registries).*
- **Sì:** dati pubblici dei registri e degli enti ([`docs/SOURCES.md`](docs/SOURCES.md)); documenti, persone e percorsi della demo **sintetici**; quello che la persona sceglie (patologia, Regione) resta sul suo dispositivo.
- **No:** referti, piani terapeutici o fascicoli veri, nemmeno per prova; dati da banche dati commerciali.

---

## Prima di ogni modifica, in 30 secondi
1. Compare un nome commerciale, un'azienda, uno sponsor, un prezzo, una classifica? **Toglilo.**
2. Stiamo dicendo a qualcuno se è adatto a uno studio, o leggendo un dato clinico? **Trasformalo in domanda per il medico.**
3. Ogni schermata rimanda al medico o ai servizi del SSN, con il 112 per le emergenze? **Aggiungilo.**
4. I dati sono ufficiali, aperti o sintetici? Le scelte della persona restano sul dispositivo? **Verificalo.**
5. Valuta la modifica con `/jury-score` (rubrica in `.claude/skills/jury-score/RUBRIC.md`): i voti si condividono solo nella chat del team.
