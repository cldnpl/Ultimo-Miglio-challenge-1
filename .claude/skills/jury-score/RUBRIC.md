# Jury scoring rubric: the 5 criteria, from 1 to 10

Internal team tool. **Scores are shown in the chat only and are never written into this repository**, its pull
requests or its CI logs (the repository becomes public at the end of the hackathon). What lives here is the method;
the numbers stay with the team.

`/jury-score` and `/judge-panel` score the project with this rubric when someone asks for it ([`CLAUDE.md`](../../../CLAUDE.md)):
the five criteria the Beautiful Hack jury uses. Evaluation and prizes are the responsibility of Codemotion and Beautiful Minds; the
challenge page says the promoter supports the initiative as a partner and takes no part in selection or evaluation.
**No weights are published:** the five criteria count the same.

| Criterion (official Italian name) | Official definition |
|---|---|
| **Challenge fit** (*Attinenza alla challenge*) | how well the solution answers the chosen challenge and follows its rules |
| **Impact** (*Impatto*) | how well the solution answers a real need of real people |
| **Accessibility** (*Accessibilità*) | how easy it is to use, even for people with little digital experience |
| **Technical quality** (*Qualità tecnica*) | solidity of the prototype, scalability and use of technology |
| **Presentation** (*Presentazione*) | clarity of the pitch, the video and the demo |

---

**How to arrive at the number:** [`METHOD.md`](METHOD.md), 10 yes/no checks per criterion with the evidence each needs;
the score is the number passed. The anchors below are the sanity check.

## How to score (5 steps, about 10 minutes)

1. **Rules gate.** Check the challenge's 10 rules (table below): by hand until the gate script exists, then with it.
   If a rule is broken, the organisers **do not evaluate** the project («Le soluzioni che non rispettano queste regole
   non saranno valutate»): Challenge fit is 1 and the rule is fixed before anything else.
2. **Read the change itself**, not its description: `git diff`, `git status` and the changed files. If something
   visible changed, look at it running, or at a phone-size screenshot.
3. **For each criterion**, in this order:
   - the **evidence** that exists (file:line, a test, a source with its date, a screenshot);
   - the **strongest objection** a strict juror would raise;
   - the **score** from 1 to 10, chosen with the anchors below. A 9 or 10 needs **every** condition of its band, with evidence.
4. **Compare** with your last scores (the last table posted in the chat for this branch). A criterion goes down? The
   change is not merged until it's fixed, unless the lead accepts the trade-off explicitly (e.g. «−1 Presentation,
   +2 Accessibility»).
5. **Show:** post the score table in the chat (template at the end).

**When to ask for an independent view.** Whoever wrote the code tends to reward it. For big changes (a new feature, the
pitch, before each judge round) use `/judge-panel`: three `juror` agents read only the real artefacts with this rubric,
and the **median** counts.

**Scoring rules.**
- Score what exists and works, not what is planned. A feature nobody has seen working scores as absent. The pre-event
  prototype (`prototipo/`) counts only if the organisers allow it (E3).
- The real promoter's and the real jury's words (`run/stand/`) outrank any simulated judge.
- Never reward a disclaimer: a weakness is answered by a mechanism, not an apology.

---

## The challenge's 10 rules: the gate

Official text (verbatim) with what each rule means for this project: [`REGOLE-CHALLENGE.md`](../../../REGOLE-CHALLENGE.md).

| # | Rule (short) | What to check (by hand now, by the gate script once it is written) |
|---|---|---|
| R1 | Non-commercial: no ads, sales, brokering, marketing data | no ads, tracking, analytics, accounts or affiliate links; no patient «leads» for trial sponsors; no paid bookings |
| R2 | No brands: no companies, promoter or partners; no commercial medicine names | none in the repository, the screens, the demo or the pitch; registry sponsor fields, titles and summaries never requested or shown; no medicine presented in a way that looks like promotion |
| R3 | Open source on GitHub, licence that excludes commercial use | `LICENSE` PolyForm Noncommercial, cited in the README; repository public before the submission |
| R4 | Within the rules: never help get around the checks or obtain unauthorised medicines | only the official stages and the legal routes (trial, compassionate use, law 648/96, AIFA 5% fund), each through the doctor or the treating centre; no «how to get it sooner», no imports |
| R5 | No shop window: no selling, recommending, «where to buy» or prices | no prices, no «where to buy», no ranking of therapies or centres |
| R6 | Official sources, no accusations | trials, centres and stages only from official registers and acts, with link and date; no judgement on hospitals or researchers; people and documents in the demo synthetic |
| R7 | Not diagnostic: no diagnosis, no eligibility for a trial, no reading of clinical values | no «sei idoneo», no match score, no question about the person's age, tests, therapies or symptoms; a trial's criteria shown as questions for the doctor; documents read only for dates and administrative fields |
| R8 | Beside the doctor and the pharmacist; 112 in an emergency | every screen leads to the doctor, the trial centre through the doctor, or the SSN services; 112 in an emergency |
| R9 | No intervention on medicines | no suggestion to start, stop or change a treatment; no comparison of therapies; a trial is never presented as a recommended cure |
| R10 | Open or synthetic data, no real health data | official open data with attribution; no real health data, not even in tests; no keys in the repository; the person's choices stay on the device |

Plus three delivery rules from the event: a **working prototype shown live** (E1), a **pitch and video** (E2), and
code **built during the hackathon** (E3: the `prototipo/` folder predates the event and is
shown only if the organisers allow it; no code from FarmacoSicuro).

---

## 1. Challenge fit (*Attinenza alla challenge*)

The chosen challenge: **«Ultimo Miglio: la cura a portata di mano»**. It asks for solutions able to:
(a) «spiegare in parole semplici gli studi clinici aperti e le tappe di una nuova terapia, a partire da registri e atti pubblici»;
(b) «orientare pazienti e famiglie tra studi, centri autorizzati e servizi, sempre insieme al medico»;
(c) «alleggerire la parte pratica della cura: documenti, rinnovi, viaggi per chi si cura lontano da casa».

**Look at**
- A1. Each of the three needs has a **real** feature that can be shown live.
- A2. The 10 rules: followed and provable (each rule tied to a file, a test or a gate check).
- A3. Official sources used and cited correctly (register, act, date), and all nine of the organisers' useful resources
  used where they fit (`docs/CHALLENGE.md`).
- A4. Delivery: live prototype, public repository with a non-commercial licence, code built during the hackathon.

| Score | Anchor |
|---|---|
| **1–2** | A rule is broken (the project is not evaluated), or nothing answers the chosen challenge. |
| **3–4** | Answers one of the three needs. Visible risks on the rules (a sponsor or a brand on screen, an eligibility judgement, real health data). |
| **5–6** | Two needs out of three. Rules followed, but neither documented nor checked. Sources cited vaguely. |
| **7–8** | All three needs, with real features. Every rule followed and provable. Official sources cited with body, link and date. |
| **9–10** | As 7–8, plus: every rule has an automatic check that blocks a change breaking it; every piece of information shows *where it comes from* (the registry line, the act in the Gazzetta Ufficiale); the doctor is in every flow; public repository. |

## 2. Impact (*Impatto*)

**Look at**
- I1. The need is **documented** with official sources: about 393 days before an innovative medicine approved in
  Europe is available in Italy (EFPIA, W.A.I.T. 2025); thousands of trials recruiting in Italy (registry count with its
  date), written for specialists, in English, under company names.
- I2. **Concrete people:** who meets the problem, where and when (a patient told by the doctor that «ci sono studi»; a
  relative searching at night; a family that must travel to a far centre; the doctor who receives the questions).
- I3. It acts **at the moment** the need arises (after the diagnosis, before the visit, before the trip, before a
  renewal expires), on the phone the person already has.
- I4. **Outcome:** what the person does next (brings the sheet to the doctor, reaches the centre through the doctor,
  doesn't miss a renewal) and evidence that it works (time to find and understand a trial, readability measured, a test
  with people).
- I5. **Scale and adoption** without commercial purposes: zero cost, all of Italy, who could adopt it (patients'
  associations, GPs, regions, hospitals' trial offices).

| Score | Anchor |
|---|---|
| **1–2** | Hypothetical need, no source. |
| **3–4** | Plausible but generic need. No concrete people, no outcome. |
| **5–6** | Documented need; clear people and moment; outcome not measured, or measured on a few cases. |
| **7–8** | Need documented with official sources; acts at the right moment; outcome measured with re-computable numbers; national coverage from official data. |
| **9–10** | As 7–8, plus: a next step with the doctor always available; reaches families and people with little digital experience; credible non-commercial adoption plan; tested with real people, with written results. |

## 3. Accessibility (*Accessibilità*)

**Look at**
- AC1. **First use with no instructions:** one question at a time (the illness, the place), ready-made examples.
- AC2. **Plain Italian:** short sentences, no jargon (a trial's phase explained in words). Objective measure: the
  **Gulpease** readability index of the interface text ≥ 60 (easy with a lower-secondary education), better ≥ 70.
- AC3. **Perception:** base text ≥ 18 px, «Testo grande», AA contrast (4.5:1) in light and dark mode, colour never
  alone (icon + word), reading aloud.
- AC4. **Interaction:** targets ≥ 44 px, keyboard and screen readers (labels, `aria-live`, visible focus), zoom allowed.
- AC5. **No barriers:** no account, nothing to install (a link or a QR is enough), works offline and on old phones.
- AC6. **Tested with people:** at least one person over 65 or with little digital experience.

| Score | Anchor |
|---|---|
| **1–2** | Needs a tutorial; technical wording; unusable on a phone. |
| **3–4** | Usable by people at ease with tech. Several fields or steps. Contrast or sizes too small. |
| **5–6** | Simple flow, but jargon or extra steps. Partial technical accessibility. |
| **7–8** | One question at a time with examples; Gulpease ≥ 60; AA contrast; icon + word; no account; works offline. |
| **9–10** | As 7–8, plus: reading aloud and large text; tested with a screen reader and with a person over 65, results written down; no entry barrier (a link or a QR code). |

## 4. Technical quality (*Qualità tecnica*)

**Look at**
- Q1. **Solidity:** green automated tests (data import, filters, the rules gate, accessibility); the sponsor and brand
  filters proven on the whole dataset; the demo survives empty or odd input and no network.
- Q2. **Scalability:** no server to grow (static pages, filtering on the device), zero marginal cost; official data
  refreshed with one command, with the snapshot date on screen.
- Q3. **Use of technology:** the AI rewrites in plain Italian, but **every sentence links to the registry line it comes
  from** and numbers and criteria are never rewritten (the AI proposes, the source decides); distance and filters
  computed on the phone, so nobody knows what you search; a QR that carries the data itself.
- Q4. **Engineering:** CI, reproducibility (one command builds the data and the site), README numbers re-computable,
  security (no keys; registry text never becomes code or markup).

| Score | Anchor |
|---|---|
| **1–2** | Doesn't work live, or it is only a mockup. |
| **3–4** | Works only on the happy path. No tests. Made-up data presented as real. |
| **5–6** | Works; some tests; an architecture that doesn't scale or depends on paid services or keys at run time. |
| **7–8** | Automated tests and re-computable numbers; real official data with dates; sponsor and brand filters proven on the whole dataset; scalable architecture; AI used with judgement. |
| **9–10** | As 7–8, plus: every generated sentence traceable to its source and checked automatically; CI blocking regressions and rule violations; works offline; tested on a real phone. |

## 5. Presentation (*Presentazione*)

**Look at**
- P1. **Pitch** of at most 3 minutes (about 450 spoken words): a concrete hook, the person, the demo, how we know it
  works, the next step. Spoken Italian, no defensive lines. Script: `docs/PITCH.md`, written on the day.
- P2. **Demo** live with a synthetic person and synthetic documents, a strong moment within 60 seconds (Tappa moves
  to the next step on the lock screen), a plan B ready. `docs/DEMO.md`, written on the day.
- P3. **Video** of at most 90 seconds: the idea in the first 10 seconds, subtitles.
- P4. **Materials:** a README understood in 30 seconds; every number traceable to its source and date; the same name and
  the same numbers everywhere; no «nome provvisorio» or TODO in sight.
- P5. **Questions:** ready answers to the hard ones (legal: sponsors, eligibility; technical: data freshness, AI
  mistakes; impact).

| Score | Anchor |
|---|---|
| **1–2** | No demo; confusing slides. |
| **3–4** | Fragile or long demo; the problem is understood late. |
| **5–6** | Clear, but long or without a strong moment; numbers without a source. |
| **7–8** | Pitch timed within 3:00; live demo with synthetic data and a strong moment; clear README; numbers with a source. |
| **9–10** | As 7–8, plus: backup video recorded; pitch rehearsed aloud at least twice; ready answers; consistent and accessible materials (subtitles, contrast). |

---

## Extra lens: innovation (not a criterion, but it decides the 1st prize)

The first prize, the **Codemotion Innovation Award**, goes to «il progetto più innovativo tra le due challenge». It has
no definition: score it 1–10 separately, **outside the average**, answering one question: *what does this project do
that existing services (the registries' search pages, information campaigns) don't?*
Candidates for us: the road of a new therapy as a parcel tracker on the lock screen (Live Activity, Live Update);
safety guards that answer before anything else, with the same test questions passing on iOS, Android and Node; an
on-device model that may only rephrase a sourced note and is checked; a registry search that never asks for sponsors
or titles, so it is sponsor-blind by construction.

---

## The score table (post it in the chat, never in the repository)

```markdown
**Jury score** · <date> · <change> · <branch>@<commit> · scored by <name, «Claude», or «judge-panel R<n> (median)»>
Rules gate: ✅ passed / ❌ <rules>

| Criterion | Before | After | Key evidence | Strongest open objection |
|---|---|---|---|---|
| Challenge fit (Attinenza) | | | | |
| Impact (Impatto) | | | | |
| Accessibility (Accessibilità) | | | | |
| Technical quality (Qualità tecnica) | | | | |
| Presentation (Presentazione) | | | | |
| **Average** | | | | |

Innovation lens (outside the average): x/10
Next 3 fixes, by points gained per hour: 1. … 2. … 3. …
```
