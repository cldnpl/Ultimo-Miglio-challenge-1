# Plan for 1 December 2026: «Ultimo Miglio: la cura a portata di mano»

Written on 30 November 2026, before the event: a proposal for the team, confirmed or changed at the kickoff right after
the 9:00 briefing (`/day-kickoff`). The challenge, verbatim: [`CHALLENGE.md`](CHALLENGE.md). The rules:
[`REGOLE-CHALLENGE.md`](../REGOLE-CHALLENGE.md). The sources, checked today: [`SOURCES.md`](SOURCES.md).

## Ground rules for the day
- **No code exists before 9:00.** Everything we show is written on the day (event FAQ) and the git history of this
  branch proves it. Never copy code from `main` (FarmacoSicuro, built before the event).
- **The 10 rules are the gate:** one broken rule and the project isn't evaluated. The five that bite here: sponsors
  and brands (2), eligibility (7), the doctor in every flow (8), legal routes only (4), open or synthetic data (10).
- **Every change is scored** with `/jury-score`; the table goes in the team chat only, in English.
- **What wins:** the 1st prize goes to «il progetto più innovativo tra le due challenge»; the five criteria count the same.

## The product (proposal)
A web app for phones: a link or a QR, nothing to install, works offline, in plain Italian. Three parts, one per need.
The product name is chosen at the kickoff, after a trademark check. Candidates: «Prossima Fermata», «Rotta»,
«CuraVicina», «La Linea della Cura».

| Part | Need | What the person does | Priority |
|---|---|---|---|
| **Studi vicino a te** | 1 and 2 | Picks an illness from a plain-Italian list and a place → the trials recruiting nearby, sorted by distance → each trial in plain Italian, every sentence linked to its line in the registry → «Cosa chiedere al medico»: the trial's criteria as questions, which the person never answers in the app | P0 |
| **La scheda per il medico** | 2 | One page for the doctor: the chosen trials, the official codes (NCT, EU CT), the original criteria, links to the registries, the person's questions. **The QR carries the data in the link itself**: the doctor scans it, with no server and no account | P0, the wow moment |
| **La strada di una cura** | 1 | The official stages of a new therapy as a metro line: trials → EMA → European Commission → AIFA → Gazzetta Ufficiale → region → centre → your doctor. Each stop has its date and its act. The typical path with official times, plus one past case already available in Italy, by active ingredient, if the organisers agree (question 4 in `run/brief.md`): never a medicine still waiting, which would look like promotion. Then «Cosa puoi fare intanto, con il medico»: the four legal routes (trial, compassionate use, law 648/96, AIFA 5% fund) | P1 |
| **Pratiche e viaggi** | 3 | From a **synthetic** document, only the dates and the administrative fields → a renewal reminder in the calendar (an .ics file). For a centre far from home: what to bring and the rights of whoever goes along (leave under law 104/1992, the S2 form for planned care in another EU country), each with its official link, verified on the day. No bookings, no brands | P2, a thin slice |

Everywhere: the doctor on every screen, and 112 in an emergency. No sponsor, no brand, no eligibility. Large text and
«Ascolta» (speech made on the device). The person's choices never leave the phone: everyone downloads the same public
snapshot, so «il server non sa niente».

### Why this can win
- **Attinenza:** one real feature per need, built from registries and public acts, «sempre insieme al medico».
- **Impatto:** the 393-day wait becomes something a family can act on this week, with the doctor.
- **Accessibilità:** one question at a time, plain Italian measured with the Gulpease index, a QR instead of forms.
- **Qualità tecnica:** official data with the snapshot date, filters on the phone, AI text traceable sentence by
  sentence, the rules checked by a machine on every commit.
- **Innovazione:** trial explanations that are sponsor-blind and traceable, and a doctor sheet whose QR carries the
  data. No public service does either today.

## Architecture (proposal)
- **Static web app** (HTML, CSS, JavaScript; a framework only if the whole team knows it), installable, offline with a
  service worker, hosted on GitHub Pages from the public repository.
- **Data build**, one command run on the day: ClinicalTrials.gov API v2 → studies recruiting with a site in Italy →
  only the fields listed in `SOURCES.md` → **sponsor fields dropped** → commercial names and company drug codes
  replaced with «farmaco sperimentale» → per-site coordinates → `data/trials.json` with the snapshot date, split by
  region if it is too big for a phone.
- **Plain Italian:** AI rewrite at build time, with the API key on one laptop and never in the repository. Each sentence
  keeps a link to its source sentence; numbers, dates and criteria are copied, never rewritten; an automatic check
  refuses eligibility words, brands and companies; a fixed template (phase, illness, city, status) is the fallback. A
  person checks the demo trials.
- **QR:** the selection is encoded in the link fragment, so the doctor's phone rebuilds the sheet from the public
  snapshot. Use an open-source QR library with a permissive licence.
- **Rules gate,** written in the first hour: a script that fails on brand or company names, sponsor fields, eligibility
  wording, prices, or a screen without the doctor and 112. It runs before every commit and in CI.
- **Tests:** the data import (sponsor fields gone, official codes kept), the filters on the whole dataset, the
  readability of the interface text, the accessibility basics.

## Timeline (1 December)
| Time | What | Output |
|---|---|---|
| 9:00–9:45 | Briefing; `/day-kickoff`; the questions to the organisers in `run/brief.md`; `/stand-question` if the promoter's team is reachable | `run/brief.md`, `run/lock.md` |
| 9:45–10:00 | Lock the product, the name and the roles; repository skeleton | first code commit, after 9:00 |
| 10:00–11:30 | Sprint 1: data build; search and list; doctor sheet and QR; rules gate; Italian text for the phases and the legal routes | first end-to-end run: illness → list → sheet → QR opened on a second phone |
| 11:30 | `/jury-score` on the running build | table in the team chat |
| 11:30–13:00 | Sprint 2: plain-Italian rewrite with source links; distance and offline; «La strada di una cura»; large text and «Ascolta» | |
| 13:00–13:30 | Lunch while working; `/judge-panel R1` and `/cut-decision` | `run/cut.md` |
| 13:30–14:45 | Sprint 3: the P2 slice only if P0 and P1 are solid; a test with someone outside the team, ideally over 65; README | |
| 14:45–15:15 | Video (at most 90 seconds, subtitles); pitch rehearsed aloud twice (`/pitch-it`) | `docs/PITCH.md`, `docs/DEMO.md` |
| 15:15 | Freeze; `/submit-guard` | `run/ORDER.md` |
| 15:45 | Submit, 15 minutes early | confirmation screenshot |

## Roles (for 5 people; merge them if fewer)
1. **Lead:** decisions, design, the phone-test loop, the pitch.
2. **Data:** the data build, the sponsor and brand filters, the snapshot.
3. **Front-end A:** search, list, trial card.
4. **Front-end B:** doctor sheet and QR, «La strada di una cura».
5. **Quality and content:** Italian text, the rules gate, accessibility, the user test, the video.

## The demo (90 seconds, synthetic person)
1. Marta, 52, Matera (synthetic): her doctor told her «ci sono studi». She picks her illness and «entro 200 km».
2. The trials recruiting near her, sorted by distance. One card in plain Italian; she taps a sentence and sees its
   line in the registry.
3. «Cosa chiedere al medico» → «Aggiungi alla scheda» → the QR. **A juror scans it** and the sheet opens on their phone.
4. «La strada di una cura»: the stops of a therapy, «circa 393 giorni in Italia».
5. Airplane mode: it still works. «Nessuno sa che cosa cerca Marta.»

Pick the demo illness from the data at 10:30: recruiting sites in at least two regions, and nothing that needs a
brand to explain.

## Risks and how we neutralise them
| Risk | Neutraliser |
|---|---|
| A sponsor or a brand in the registry text (rule 2) | sponsor fields dropped at import; title and summary filter; the gate; tests on the whole dataset |
| Eligibility creeping in (rule 7) | nothing about the person except illness, place and distance; criteria shown as questions for the doctor; the gate refuses «idoneo», «sei adatto», «compatibilità» |
| A medicine presented in a way that looks like promotion (rule 2) | active ingredient only; past cases only, with the organisers' agreement; no medicine still waiting for approval |
| «Recruiting» no longer true | the site's own status, the registry update date on screen, «conferma con il centro, attraverso il medico» |
| AI mistakes in the plain-Italian text | sentence-to-source links, numbers and criteria copied, template fallback, a person checks the demo trials |
| Data too big for a phone | fields trimmed; split by region |
| No network at the venue | offline snapshot; backup video |
| The submission repository | `main` holds FarmacoSicuro, built before the event: submit «Ultimo Miglio» from a new public repository with only this branch, or make this branch the default; update the URL in the `LICENSE` notice to match. Decide with the lead before 15:00 |
