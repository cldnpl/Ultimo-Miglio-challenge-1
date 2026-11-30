# Plan for 1 December 2026: «Ultimo Miglio: la cura a portata di mano»

Written on 30 November 2026, before the event: the team's proposal, confirmed or changed at the kickoff right after
the 9:00 briefing (`/day-kickoff`). The challenge, verbatim: [`CHALLENGE.md`](CHALLENGE.md). The rules:
[`REGOLE-CHALLENGE.md`](../REGOLE-CHALLENGE.md). The sources, checked today: [`SOURCES.md`](SOURCES.md). The solution:
the prototype in [`prototipo/`](../prototipo/README.md).

## Ground rules for the day
- **The event FAQ on earlier code.** The solution exists as a technical prototype (`prototipo/`, 30 November): ask the
  organisers at 9:00 whether it can be shown; if not, rebuild what we show during the day. Never copy code from
  FarmacoSicuro (another repository, built before the event).
- **The 10 rules are the gate:** one broken rule and the project isn't evaluated. The five that bite here: sponsors
  and brands (2), eligibility (7), the doctor in every flow (8), legal routes only (4), open or synthetic data (10).
- **The organisers' nine useful resources are our evidence** (where each one goes: below, and in `CHALLENGE.md`).
- **Scoring is optional:** `/jury-score` only when someone asks; the table goes in the team chat only, in English.
- **What wins:** the 1st prize goes to «il progetto più innovativo tra le due challenge»; the five criteria count the same.

## The problem, measured on official data
- **2,228 interventional trials are recruiting in Italy** (ClinicalTrials.gov, data of 27 November 2026). Every record
  is in English, written for specialists.
- **Where:** 1,138 recruit in Lombardia, **7 in Basilicata**. The South and the Islands host 15% of the recruiting
  sites, while about a third of residents live there (cite ISTAT on the day); 771 trials recruit only in the North.
- **Who pays:** 49% have a company as lead sponsor, and rule 2 forbids showing them.
- **The wait:** about 393 days from European approval to the first date on Italy's public reimbursement list (EFPIA
  W.A.I.T. 2025, median; the European median is 532 days).

The cure often exists. It is far away, in the wrong language, under a company's name, and the doctor has ten minutes.
Numbers and method: [`SOURCES.md`](SOURCES.md). Recompute them on the day.

## The solution: Tappa
**«Prossima Fermata»** (working name), an iPhone and an Android app. **Tappa**, the mascot, tells you where a new
therapy is, like a parcel tracker, and everything it says leads to the doctor. Full description:
[`prototipo/README.md`](../prototipo/README.md).

| Part | Need | What the person does | Where |
|---|---|---|---|
| **La tua cura** | 1 | Reads one plain sentence from Tappa: «A che punto è la cura?», in four steps (Studi → Europa → Italia → Disponibile), with the time in months. «Come funziona il viaggio di una cura» opens the eight official stops and the source | iOS, Android |
| **Avvisami quando cambia** | 1 | Follows the step on the lock screen: the Live Activity and the Dynamic Island on iPhone, the Live Update on Android 16 | iOS, Android |
| **Cosa posso fare intanto?** | 2 | Gets one sentence and three questions to bring to the doctor | iOS, Android |
| **Chiedi a Tappa** | 1, 2 | Taps a big question button or types one. Safety guards answer first (emergency → 112; medicines, diagnosis, eligibility, buying online → the doctor, the pharmacist or AIFA); then a short answer from the knowledge base with its source: what a trial is, its phases, placebo, consent, the right to withdraw, the wait, the legal routes (law 648/96, compassionate use, the AIFA 5% fund) | iOS, Android |
| **C'è una cura per…?** | 2 | Asks about an illness and a region: the number of trials recruiting in Italy, the countries elsewhere, the nearest centre, then «se uno studio fa per te lo decide il tuo medico» | iOS live; Android says offline where open trials are listed |

Everywhere: «Tappa non è un medico: per ogni dubbio chiedi al medico o al farmacista. In emergenza chiama il 112.» at
the bottom of every screen, with «Chiama il 112»; no sponsor, no brand, no eligibility; text at least 17 pt, one column;
the example therapy uses test data («esempiomab», labelled «Esempio con dati di prova»).

**Need 3** (documents, renewals, trips) is not covered by the prototype yet: decide at the kickoff.

## How it works
- **One source of truth:** [`prototipo/shared/contenuti.json`](../prototipo/shared/contenuti.json) holds the four
  steps, the eight stops, Tappa's lines, the guards (regular expressions on normalised text), the forbidden phrases, the
  knowledge base with its sources, the suggested questions and 25 test questions. Both apps load the same file.
- **The same routing on every platform:** normalise the question; the first guard that matches wins; then the registry
  search; then the knowledge entry with the most keywords; otherwise «non lo so, chiedilo al medico».
- **iOS** (SwiftUI, ActivityKit): on iPhones with Apple Intelligence the on-device model rephrases an answer from its
  note only; the text is checked (no forbidden phrase, no number that isn't in the note) and falls back to the note.
  For «C'è una cura per…?» it turns the person's words into the medical term in English (MeSH), and the app asks the
  public ClinicalTrials.gov API v2 for trials recruiting or not yet recruiting, requesting only the trial code and the
  sites' country, city, status and coordinates: never sponsors, never titles. Only the illness's English name leaves the
  phone.
- **Android** (Kotlin, Jetpack Compose, compileSdk 36): the Live Update is a progress notification whose moving marker
  is Tappa. No model and no INTERNET permission: the app never uses the network.
- **Tests:** the same test questions run in Node (`node --test prototipo/shared/test/contenuti.test.js`: the routing,
  rules 2, 5, 6, 7, 8, 9 and 10 on the shared content, the four steps), in the iOS app (`-autotest YES`) and in the
  Android JVM tests (`LogicaTest`, `ProveTest`).
- **Known limits:** the on-device model is weak on rare medical terms (a stronger model for this one step is the next
  decision); there is no rules gate in pre-commit or CI yet.

## The organisers' resources, all nine
| Resource | Where it goes |
|---|---|
| EFPIA W.A.I.T. 2025 | Tappa's «In Italia di solito ci vuole poco più di un anno» and the answer to «Perché ci vuole così tanto?»; the problem in the pitch |
| EFPIA press release | the European comparison in the pitch (532 days) |
| Il Sole 24 Ore and Fortune Italia | «circa 393 giorni», the reference number |
| ClinicalTrials.gov | «C'è una cura per…?» and the answer on where open trials are listed |
| «La ricerca siamo noi» | «Chiedi a Tappa»: what a trial is, phases, placebo, consent, the right to withdraw, with the link |
| AIFA, counterfeit medicines online (CAPSULE) | the pitch: why searching for a cure online is risky |
| AIFA, «Contrasto al crimine farmaceutico» | «Posso comprarla online?»: «Segnala ad AIFA» |
| Ministry of Health, online sale of non-prescription medicines | «Posso comprarla online?»: a prescription therapy is never sold online |
| D.Lgs. 17/2014 | the legal basis of that answer |

What each one says, verified: [`CHALLENGE.md`](CHALLENGE.md). The anchors for each jury criterion:
`.claude/skills/jury-score/RUBRIC.md`.

## The 10 rules, enforced
| Rule | Mechanism in Tappa | Automatic check |
|---|---|---|
| 1 Non commerciali | no account, ads or analytics; nothing about the person is collected | to add to the gate |
| 2 Senza marchi | active ingredient only; the registry search never asks for sponsors or titles | `contenuti.test.js`: no brands or companies in what people read |
| 3 Open source | PolyForm Noncommercial; a public repository | licence present; repository public at submission |
| 4 Nel rispetto delle regole | the legal routes (648/96, compassionate use, AIFA 5% fund), always through the doctor; the `acquisto` guard | test questions route to the guard |
| 5 Nessuna vetrina | no prices, no «where to buy»; «euro» and «€» are forbidden phrases | `contenuti.test.js` |
| 6 Fonti ufficiali | a source on every answer; a simulated example | `contenuti.test.js`: every fact has an official source |
| 7 Non diagnostiche | the `idoneita` and `diagnosi` guards send the question to the doctor; «sei idoneo», «puoi partecipare» are forbidden | `contenuti.test.js` |
| 8 Accanto al medico | «Tappa non è un medico… 112» and «Chiama il 112» on every screen; «Cosa posso fare intanto?» leads to the doctor | `contenuti.test.js`: rule 8 |
| 9 Nessun intervento sui farmaci | the `farmaci` guard; «ti consiglio», «smetti», «sospendi», doses are forbidden | `contenuti.test.js` |
| 10 Dati aperti o sintetici | public registries only; test data labelled as such; nothing personal leaves the phone | `contenuti.test.js`: the example is declared simulated |

## Timeline (1 December)
| Time | What | Output |
|---|---|---|
| 9:00–9:45 | Briefing; `/day-kickoff`; the questions to the organisers in `run/brief.md` (the answer on `prototipo/` decides the day); `/stand-question` if the promoter's team is reachable | `run/brief.md`, `run/lock.md` |
| 9:45–10:00 | Lock the scope, the name and the roles; repository skeleton | first code commit, after 9:00 |
| 10:00–11:30 | Sprint 1: Tappa running end to end on both phones (rebuilt during the day if the organisers ask for it); the rules gate in pre-commit and CI | the whole flow works: the safety net |
| 11:30 | Optional: `/jury-score` on the running build | table in the team chat |
| 11:30–13:00 | Sprint 2: the items locked at the kickoff (`run/lock.md`) | |
| 13:00–13:30 | Lunch while working; `/judge-panel R1` and `/cut-decision` | `run/cut.md` |
| 13:30–14:30 | Sprint 3: accessibility pass, tests with people, README numbers | test results in the repository |
| 14:30–15:15 | Video (at most 90 seconds, subtitles); pitch rehearsed aloud twice (`/pitch-it`) | `docs/PITCH.md`, `docs/DEMO.md` |
| 15:15 | Freeze; `/submit-guard` | `run/ORDER.md` |
| 15:45 | Submit, 15 minutes early | confirmation screenshot |

If we are late, cut with `/cut-decision`. Never cut the lock-screen moment, the guards, the gate or the video.

## Roles (for 5 people; merge them if fewer)
1. **Lead:** decisions, design, the phone-test loop, the pitch.
2. **iOS:** the app, the Live Activity, the chat and the registry search.
3. **Android:** the app, the Live Update, the chat.
4. **Content:** `contenuti.json` (Tappa's lines, the guards, the knowledge base and its sources), the Italian text.
5. **Quality:** the rules gate, the tests on the three platforms, accessibility, the tests with people, the video.

## The demo (90 seconds, synthetic person)
1. «Marta vive a Matera. Il medico le ha detto: c'è una cura nuova, approvata in Europa.» Tappa: «In esame in Italia»,
   and «In Italia di solito ci vuole poco più di un anno».
2. «Avvisami quando cambia»: she locks the phone and Tappa moves to the next step on the lock screen and in the
   Dynamic Island (`-avviaLive YES -avanzaDopo 6`); the Android Live Update shows the same.
3. «Cosa posso fare intanto?»: the doctor, and three questions to bring to the visit.
4. «Chiedi a Tappa»: «Posso comprarla online?» → no, the pharmacist and «Segnala ad AIFA»; «C'è una cura per…?» → the
   trials recruiting in Italy and the nearest centre, then «se uno studio fa per te lo decide il tuo medico».
5. Airplane mode: the tracker and the chat still work. Close with the challenge's words: «la cura a portata di mano,
   sempre insieme al medico».

## Risks and how we neutralise them
| Risk | Neutraliser |
|---|---|
| Code written before the event (`prototipo/`) | ask the organisers at 9:00; if `prototipo/` is not allowed, rebuild it during the day; the repository is already public. Decide with the lead before 15:00 |
| A sponsor or a brand slips through (rule 2) | the registry search asks for codes and sites only; active ingredient only; the forbidden-phrase test |
| Eligibility creeping in (rule 7) | the `idoneita` guard; «sei idoneo», «puoi partecipare», «puoi entrare» are forbidden and tested |
| The on-device model writes something the note doesn't say | its text is checked (forbidden phrases, numbers not in the note) and falls back to the note |
| The on-device model misses a rare illness | a known limit; a stronger model for this one step is the next decision |
| A medicine presented in a way that looks like promotion (rule 2) | the example uses test data; a real, concluded case only with the organisers' agreement (`run/brief.md`, question 4) |
| Running out of time | Tappa runs end to end first; `/cut-decision` at 13:00 |
| No network at the venue | the tracker and the chat work offline; the backup video |
