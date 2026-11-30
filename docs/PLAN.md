# Plan for 1 December 2026: «Ultimo Miglio: la cura a portata di mano»

Written on 30 November 2026, before the event: the team's proposal, confirmed or changed at the kickoff right after
the 9:00 briefing (`/day-kickoff`). The challenge, verbatim: [`CHALLENGE.md`](CHALLENGE.md). The rules:
[`REGOLE-CHALLENGE.md`](../REGOLE-CHALLENGE.md). The sources, checked today: [`SOURCES.md`](SOURCES.md).

## Ground rules for the day
- **The event FAQ on earlier code.** A technical prototype exists (`prototipo/`, 30 November): ask the organisers at
  9:00 whether it can be shown; if not, rebuild what we show during the day. Never copy code from `main` (FarmacoSicuro,
  built before the event).
- **The 10 rules are the gate:** one broken rule and the project isn't evaluated. The five that bite here: sponsors
  and brands (2), eligibility (7), the doctor in every flow (8), legal routes only (4), open or synthetic data (10).
- **The organisers' nine useful resources are our evidence,** all of them used (where: below, and in `CHALLENGE.md`).
- **Every change is scored** with `/jury-score`; the table goes in the team chat only, in English.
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

## The product
**«Prossima Fermata»** (working name, trademark check at the kickoff): a free web app that finds the trials recruiting
near you, explains them in plain Italian with a receipt for every sentence, and carries them to your doctor in a QR
code, with no server knowing what you searched.

| Part | Need | What the person does | Priority |
|---|---|---|---|
| **Studi vicino a te** | 1, 2 | Picks an illness from a plain-Italian list and a place → the trials recruiting nearby, sorted by distance → each trial in plain Italian; tapping a sentence shows the registry line it comes from → «Cosa chiedere al medico»: the trial's criteria as questions, never answered in the app → «Che cos'è uno studio clinico» | P0 |
| **La scheda per il medico** | 2 | An A4 sheet and a QR: the chosen trials, the official codes (NCT, EU CT), the original criteria, links to the registries, the person's questions. The data travel inside the link: the doctor scans it, with no server and no account | P0, the wow moment |
| **La strada di una cura** | 1 | The official stages, from European approval to the first date on the reimbursement list, as a metro line with the act at each stop and «circa 393 giorni». «Cosa puoi fare intanto, con il medico»: trial, compassionate use, law 648/96, AIFA 5% fund. «Attenzione alle scorciatoie»: a new therapy is never bought online, how to recognise an illegal offer, «Segnala ad AIFA» | P1 |
| **Pratiche e viaggi** | 3 | Renewal reminders in the phone's calendar (an .ics file with alarms); for a centre far from home, what to bring and the rights of whoever goes along (leave under law 104/1992, the S2 form for planned care in another EU country), each with its official link, verified on the day. No bookings, no brands | P2, a thin slice |

Everywhere: the doctor on every screen and 112 in an emergency; no sponsor, no brand, no eligibility; large text and
«Ascolta» (on-device voices only); the person's choices never leave the phone.

## Three technical ideas (the innovation prize)
1. **«Ogni frase ha la sua ricevuta»: AI you can check.** Each registry record goes to the AI as a document whose
   blocks are its source lines (title, each summary sentence, each eligibility criterion), with citations on. Every
   Italian sentence comes back with the indexes of the lines it used, so tapping it lights up its line in the registry.
   A deterministic verifier drops any sentence without a citation, with a number, date or code that isn't in its cited
   lines, or with a forbidden word (brand, company, eligibility, advice). A failed card falls back to a fixed template
   built from the registry fields. The AI proposes, the registry decides.
2. **«Il server non sa niente»: privacy by architecture.** Everyone downloads the same static snapshot; search,
   distance and filters run on the phone. The QR puts the selection in the link's fragment (after `#`), which browsers
   never send to a server: a patient-to-doctor channel with no backend. No account, no cookies, no analytics; the
   content security policy blocks every third-party request.
3. **«Regole come test»: rules as code.** Each record's sponsor name first scrubs that same name from its own title and
   summary, then the field is deleted. Commercial names become the active ingredient through AIFA's medicines list;
   company drug codes become «farmaco sperimentale». A gate in pre-commit and CI fails on any brand, company, sponsor
   field, eligibility phrase, price, or screen without the doctor and 112; the README shows the counters.

## Architecture
### Data pipeline (one command, and a nightly GitHub Action)
1. **Fetch** from the ClinicalTrials.gov API v2: trials recruiting or not yet recruiting with a site in Italy, with each
   site's status and coordinates. The EU CT number, where present (622 trials), links to CTIS.
2. **Sponsor-blind transform** (above).
3. **Geography:** site → region with ISTAT's list of municipalities (98.9% matched on 30 November; an alias table for
   the rest).
4. **Lay vocabulary:** the registry's MeSH conditions → the Italian names people use, drafted by the AI and checked by a
   person for the top 100; AIFA's trial file (frozen in 2024) supplies Italian condition names as a seed.
5. **AI cards** for new or changed trials only (keyed on the registry's update date), then the **verifier**.
6. **Output:** `claims.json` (every number in the README recomputed) and static files (a small search index plus
   per-region detail files), deployed to GitHub Pages.

### The AI step
- Claude Opus 5.5 (`claude-opus-5-5`), at build time only. The API key stays on one laptop, never in the repository;
  only public registry text is sent, never anything about a person.
- Each record is a custom-content document with one block per source line and citations enabled; each cited sentence
  returns a `content_block_location` (block indexes).
- Citations can't be combined with structured outputs (the API returns a 400): the output is plain text with fixed
  Italian headings, which the verifier parses.
- Effort set explicitly (Opus 5.5 defaults to `medium`): compare `medium` and `high` on 30 trials by the verifier's pass
  rate and keep the cheaper one that passes.
- The shared instructions, the glossary and two worked examples are prompt-cached; the per-trial document comes after
  the cache breakpoint.
- The demo region runs live; the rest goes through the Batch API at half price (results keyed by `custom_id`).
- `stop_reason` is always checked: a refusal or a failed check gives the template card.
- Cost estimate: the median trial has about 2,600 characters, so all 2,228 cards cost roughly $60 with the Batch API
  (about double without); after that, only new or changed trials. The team decides.

### The verifier
Every sentence cites at least one source line; every number, date and code in it appears in its cited lines; no
brand, company, sponsor, eligibility or advice words; the summary scores Gulpease ≥ 60; the fixed sections are present.
A failure gives the template card. A person audits 20 random cards and writes the result in the repository.

### The app
A static web app, installable and offline-first (a service worker caches the snapshot). Search on the phone with
Italian synonyms (MiniSearch); distance with the haversine formula; a QR library plus `CompressionStream` for a small
payload; print styles for the A4 sheet; `.ics` files with alarms for renewals; speech synthesis with on-device voices.

### Tests, all blocking in CI
Pipeline and verifier unit tests; the QR encode/decode round trip; Playwright on phone viewports (search → sheet →
decode the QR → doctor view, also offline); axe-core with zero violations; Gulpease ≥ 60 on every interface text; the
R1–R10 gate.

## The organisers' resources, all nine
| Resource | Where it goes |
|---|---|
| EFPIA W.A.I.T. 2025 and its press release | «La strada di una cura» (where the wait starts and ends, Italy's 393 days, the European 532) and the pitch |
| Il Sole 24 Ore and Fortune Italia | «circa 393 giorni», the reference number |
| ClinicalTrials.gov | the data of «Studi vicino a te» and the map |
| «La ricerca siamo noi» | «Che cos'è uno studio clinico», written by us, with the link |
| AIFA, counterfeit medicines online (CAPSULE) | «Attenzione alle scorciatoie»: why searching for a cure online is risky |
| AIFA, «Contrasto al crimine farmaceutico» | «Segnala ad AIFA» |
| Ministry of Health, online sale of non-prescription medicines | «Attenzione alle scorciatoie»: a prescription therapy is never sold online |
| D.Lgs. 17/2014 | the legal basis of that card |

What each one says, verified: [`CHALLENGE.md`](CHALLENGE.md).

## What the top band of each criterion needs, and our proof
The anchors are in `.claude/skills/jury-score/RUBRIC.md`.

| Criterion | The 9–10 band needs | Our proof | Ready by |
|---|---|---|---|
| Attinenza | all three needs live; every rule enforced by a blocking check; every fact shows its source; the doctor in every flow; public repository | the four parts working; the gate in CI; the receipt behind every AI sentence and «Fonte» on every card; a new public repository | 13:30 (repository 15:45) |
| Impatto | the need measured with official sources; acts at the right moment; outcome measured; national coverage; tested with real people | the regional map and the 393 days; the sheet before the visit; 3+ people timed and asked three comprehension questions (one over 65, by phone), results in the repository; all 20 regions; the adoption plan (patients' associations, GPs, regions, at no cost) | 14:30 |
| Accessibilità | one question at a time; Gulpease ≥ 60; AA contrast; icon plus word; no account; offline; read aloud; large text; screen reader and over-65 tests | the CI checks, a VoiceOver pass on a real iPhone, the phone test | 14:30 |
| Qualità tecnica | tests and recomputable numbers; real dated data; filters proven on the whole dataset; scalable; AI with judgement; every sentence traceable and checked automatically; offline; a real phone | everything under «Architecture» | 14:30 |
| Presentazione | pitch within 3:00; live demo with a strong moment; clear README; sourced numbers; backup video; two rehearsals; ready answers | the demo below; the subtitled video; the Q&A from `pitch-coach` | 15:15 |

## The 10 rules, enforced
| Rule | Mechanism | Automatic check |
|---|---|---|
| 1 Non commerciali | no account, ads, analytics, or patient «leads» for sponsors | no tracking scripts, no third-party requests |
| 2 Senza marchi | sponsor-blind transform; active ingredient only | 0 brands, companies or sponsor fields in screens and data |
| 3 Open source | PolyForm Noncommercial; a new public repository | licence present; repository public at submission |
| 4 Nel rispetto delle regole | only the official stages and the legal routes, through the doctor | no shortcut or import wording |
| 5 Nessuna vetrina | no prices, no «where to buy», no ranking of centres | price and ranking wording |
| 6 Fonti ufficiali | source and date on every card; synthetic people in the demo | every card has a source |
| 7 Non diagnostiche | criteria shown as questions for the doctor; filters only illness, place, distance | eligibility wording; no checkboxes beside criteria |
| 8 Accanto al medico | «Porta al medico» ends every flow; 112 at the bottom of every screen | every screen has both |
| 9 Nessun intervento sui farmaci | no advice to start, stop or change a treatment; no comparisons | advice wording |
| 10 Dati aperti o sintetici | public registries only; nothing personal reaches the AI | no keys or personal data in the repository |

## Timeline (1 December)
| Time | What | Output |
|---|---|---|
| 9:00–9:45 | Briefing; `/day-kickoff`; the questions to the organisers in `run/brief.md`; `/stand-question` if the promoter's team is reachable | `run/brief.md`, `run/lock.md` |
| 9:45–10:00 | Lock the product, the name and the roles; repository skeleton | first code commit, after 9:00 |
| 10:00–11:30 | Sprint 1: pipeline with template cards (no AI yet), search, card, doctor sheet and QR, the rules gate | the whole flow works: the safety net |
| 11:30 | `/jury-score` on the running build | table in the team chat |
| 11:30–13:00 | Sprint 2: AI cards for the demo region, the verifier, tap-a-sentence; start the batch for the rest of Italy; the map; CI | |
| 13:00–13:30 | Lunch while working; `/judge-panel R1` and `/cut-decision` | `run/cut.md` |
| 13:30–14:30 | Sprint 3: «La strada di una cura» (with «Che cos'è uno studio clinico» and «Attenzione alle scorciatoie»), reminders, accessibility pass, tests with people, README numbers | test results in the repository |
| 14:30–15:15 | Video (at most 90 seconds, subtitles); pitch rehearsed aloud twice (`/pitch-it`) | `docs/PITCH.md`, `docs/DEMO.md` |
| 15:15 | Freeze; `/submit-guard` | `run/ORDER.md` |
| 15:45 | Submit, 15 minutes early | confirmation screenshot |

If we are late, cut the travel content down to reminders only, then the metro line down to a static page. Never cut the
QR moment, the receipts, the gate or the video.

## Roles (for 5 people; merge them if fewer)
1. **Lead:** decisions, design, the phone-test loop, the pitch.
2. **Data:** the pipeline, the sponsor and brand filters, the AI step and the verifier.
3. **Front-end A:** search, list, trial card with the receipts.
4. **Front-end B:** doctor sheet and QR, «La strada di una cura», the map.
5. **Quality and content:** Italian text, the rules gate, accessibility, the tests with people, the video.

## The demo (90 seconds, synthetic person)
1. The map: «Marta vive a Matera. Nella sua regione reclutano 7 studi. In Lombardia 1.138.»
2. Her illness and «entro 250 km»: the trials sorted by distance, with centres in nearby regions.
3. She taps a sentence and its registry line lights up: «L'AI propone, la fonte decide.»
4. «Porta al medico»: the QR. **A juror scans it** and the doctor's view opens on their phone; nothing went through a
   server.
5. Airplane mode: everything still works. Close with the challenge's words: «la cura a portata di mano, sempre insieme
   al medico».

Pick the demo illness from the data at 10:30: recruiting sites in at least two regions near Matera, and nothing that
needs a brand to explain.

## Risks and how we neutralise them
| Risk | Neutraliser |
|---|---|
| The AI writes something the registry doesn't say | receipts, the verifier, the template fallback, the audit of 20 cards |
| A sponsor or a brand slips through (rule 2) | sponsor fields dropped after scrubbing; the brand list; the gate; tests on the whole dataset |
| Eligibility creeping in (rule 7) | only illness, place and distance; criteria as questions; no checkboxes; the gate refuses «idoneo», «sei adatto», «compatibile» |
| A medicine presented in a way that looks like promotion (rule 2) | active ingredient only; past cases only, with the organisers' agreement; never a medicine still waiting |
| «Recruiting» no longer true | the site's own status, the registry update date on screen, «conferma con il centro, attraverso il medico» |
| Running out of time | template cards first: the whole flow works by 11:30 |
| No network at the venue | the offline snapshot; the backup video |
| Code written before the event (`prototipo/`, and `main`) | ask the organisers at 9:00; if `prototipo/` is not allowed, rebuild it during the day and submit from a new public repository with only the day's history; otherwise make this branch the default and update the URL in the `LICENSE` notice. Decide with the lead before 15:00 |
