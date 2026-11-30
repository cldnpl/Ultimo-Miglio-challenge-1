# The scoring method: 10 checks per criterion, the score is the number passed

`RUBRIC.md` says what each score level looks like. This file says **how to arrive at the number**, so that two people
scoring the same build get the same result. Every score comes from these checks; the rubric's anchors are only a
sanity check afterwards.

## The rules of the method

1. **Each criterion has 10 checks, each worth 1 point.** The score is the number of checks passed (minimum 1).
2. **A check passes only with evidence that exists now**, written next to it in the score table:
   - a file and line (`prototipo/shared/contenuti.json:12`);
   - a command and its output (`node --test prototipo/shared/test/` → `pass 9, fail 0`);
   - a screenshot path that someone actually looked at;
   - a link to a source with its date.
   A plan, a TODO, «it should work» or a feature nobody has seen running is **not** evidence: the check fails.
3. **No half points.** If a check is only partly true, it fails, and the table says what is missing.
4. **Caps** that override the count:
   - a broken challenge rule (R1–R10 in `RUBRIC.md`) → Challenge fit = **1** («NOT EVALUABLE»);
   - if the organisers say code written before the event cannot be shown (E3), only what was rebuilt during the
     event counts: re-run every check on the rebuilt version.
5. **Score the build, not the intention:** run the app (simulator, emulator or phone) before scoring anything visible.
6. **Write down every failed check with the reason.** The next fixes are the failed checks worth the most points per hour.
7. **Score every criterion independently.** One weakness counts once, under the criterion it belongs to.

## Challenge fit (Attinenza): «quanto la soluzione risponde alla sfida scelta e ne rispetta le regole»

| # | Check | How to verify |
|---|---|---|
| A1 | Need 1a: the stages of a new therapy are shown **from real public acts or registries**, with the act and date at each stage | Open «La tua cura»: each stage links to an official act (EMA, AIFA, Gazzetta Ufficiale). An example with invented data fails |
| A2 | Need 1b: open trials are **explained in plain Italian**, not only listed | A trial opens to an explanation in Italian (phase, what is tested, where), each sentence traceable to the registry |
| A3 | Need 2: the person is **oriented among studies, centres and services, with the doctor** | «Per te» shows open studies and where care exists; «Cosa posso fare intanto?» leads to the doctor |
| A4 | Need 3: **paperwork, renewals or trips** are made lighter by a working feature | A renewal reminder, a travel checklist or a document helper works end to end on screen |
| A5 | **All 10 challenge rules pass** (if not, the cap applies) | The manual pass or the gate script on every changed file, ✅ for R1–R10, written in the table |
| A6 | **At least 8 of the 10 rules have an automatic check** that fails a broken change | Count the rules covered by `prototipo/shared/test/`, the app tests and the gate script |
| A7 | **Every fact on screen shows its source** (registry, Ministry, AIFA, EFPIA) with a link | Walk every screen: no number or claim without «Fonte» |
| A8 | **The doctor (or pharmacist) and 112 are reachable from every screen**, the onboarding included | Walk every screen, including the full-screen ones |
| A9 | **At least 7 of the organisers' 9 resources are used in the product** (not only cited in the docs) | Map each resource to a screen or a data file (`docs/CHALLENGE.md`) |
| A10 | **Delivery is ready:** public repository, non-commercial `LICENSE`, the E3 question answered and written in `run/lock.md` | `gh repo view` (public), `LICENSE`, `run/lock.md` |

## Impact (Impatto): «quanto la soluzione risponde a un bisogno reale delle persone»

| # | Check | How to verify |
|---|---|---|
| I1 | The need is **quantified with an official source and date** | At least one number in the README or the pitch with its source (e.g. 393 days, EFPIA W.A.I.T. 2025) |
| I2 | The **gap is measured on official data by us** and can be recomputed | A number we computed (trials by region, wards by region) with the script or command that recomputes it |
| I3 | **Concrete people and the moment of use** are defined | Personas and «when they open the app» in `docs/PLAN.md` or the pitch |
| I4 | The product **changes what the person does next**, and the next step is the doctor | On screen: an action like «Porta al medico», «Condividi le domande» |
| I5 | **National coverage:** all 20 regions, from official data | Data files cover every region; the app answers for any region |
| I6 | **Honest on edge cases:** a rare name, an unknown illness or no results give a clear answer, never a wrong one | Try an acronym, a rare disease, nonsense text: no crash, no invented result, «non so» where true |
| I7 | **Tested with at least 3 real people** outside the team, results written | `run/test-con-persone.md` with what each person did and said |
| I8 | **At least one tester is over 65 or has little digital experience** | Same file |
| I9 | **An outcome is measured** (time to the answer, questions understood) and can be recomputed | Numbers in the test file, with how they were measured |
| I10 | A **non-commercial adoption plan** names who would use it and how (patients' associations, GPs, regions: types, never companies) | `docs/PLAN.md` or the pitch |

## Accessibility (Accessibilità): «quanto è facile da usare, anche per chi ha poca dimestichezza con il digitale»

| # | Check | How to verify |
|---|---|---|
| AC1 | **First use without instructions:** the onboarding takes at most 5 questions, each skippable | Run it from a reset profile |
| AC2 | **One main action per screen** | Walk every screen: at most one prominent button |
| AC3 | **Readability measured:** Gulpease ≥ 60 on all interface text | A script that computes Gulpease on `contenuti.json` and the UI strings, with its output |
| AC4 | **Large text works:** base text ≥ 17 pt and the «Testo grande» option enlarges every screen without cutting text | Screenshots with the option on |
| AC5 | **Contrast AA (4.5:1)** on all text, light and dark mode | A contrast check on the colours used, with its output |
| AC6 | **Colour is never alone:** every state has an icon or a word | Walk the screens |
| AC7 | **Screen reader pass:** VoiceOver (iOS) and TalkBack (Android) read every element in a sensible order | Notes of the pass, element by element |
| AC8 | **No account, and the core works offline** (onboarding, «Dove ci si cura», the explanations) | Airplane mode on the simulator: the core screens still answer |
| AC9 | **Read aloud** is available for Tappa's answers | The button exists and speaks (on-device voice) |
| AC10 | **Tested with a person over 65** (the same test as I8 counts here too) | `run/test-con-persone.md` |

## Technical quality (Qualità tecnica): «solidità del prototipo, scalabilità e uso della tecnologia»

| # | Check | How to verify |
|---|---|---|
| Q1 | **Runs live on both platforms** (iOS simulator and Android emulator) through the whole demo flow | Screenshots of the flow on both |
| Q2 | **Tested on at least one real phone** | Photo or screen recording from the device |
| Q3 | **Automated tests green** on every component | `node --test prototipo/shared/test/`; iOS `-autotest YES`; Android `./gradlew :app:testDebugUnitTest` (counts and 0 failures) |
| Q4 | **Same content and rules on both platforms, proven by shared test questions** | The same `prove` pass in Node, iOS and Android |
| Q5 | **Official data with a date, rebuilt by a script** | `prototipo/shared/strumenti/` scripts and the source/date in each data file |
| Q6 | **AI on the device with guardrails, an output check and a fallback** | Guards before the model; the output check (forbidden phrases, numbers in the note); the dictionary fallback, each covered by a test |
| Q7 | **Error states verified:** no network, zero results, unknown term each give the right message | Tests plus one screenshot each |
| Q8 | **Privacy verified:** what leaves the phone is only the illness's name; permissions and SDK uploads checked | The manifest's permissions, the requests in the code, no analytics |
| Q9 | **CI runs the tests and the rules gate on every push** | A workflow file and a green run |
| Q10 | **Scales at zero marginal cost:** no backend of ours, static or public data | Architecture in the README |

## Presentation (Presentazione): «chiarezza del pitch, del video e della demo»

| # | Check | How to verify |
|---|---|---|
| P1 | **Pitch script** written, at most 450 spoken words (3:00) | `docs/PITCH.md`, word count |
| P2 | **Rehearsed aloud at least twice**, timed under 3:00 | Times written in `docs/PITCH.md` |
| P3 | **Demo script** with the strong moment within the first 60 seconds | `docs/DEMO.md` |
| P4 | **The demo has a plan B** that works without network or with a crash | The backup path in `docs/DEMO.md`, tried once |
| P5 | **Video** of at most 90 seconds, with subtitles, the idea in the first 10 seconds | The file and its length |
| P6 | **README understood in 30 seconds:** what it is, for whom, try it, how it works | Ask someone outside the team to explain it back |
| P7 | **Every number in the materials has its source and date** | Read README, slides and pitch: each number traced |
| P8 | **A Q&A sheet** with at least 8 hard questions (rules, data, AI, impact) and short answers | In `docs/PITCH.md` |
| P9 | **The same name and the same numbers everywhere**, no «provvisorio», no TODO | Search the materials |
| P10 | **Slides:** at most 6, readable (contrast, large text) | The file |

## Innovation (not a criterion, decides the 1st prize)

Scored 1–10 separately, outside the average, by answering in one sentence each: what does it do that no public service
does today; what is technically new; what will a juror remember tomorrow. Write the three sentences next to the score.

## The table to post in the chat (never in the repository)

For each criterion: the score (checks passed), the list of passed checks with their evidence, the failed checks with
the reason. Then the average of the five, the innovation score, and the next 3 fixes chosen among the failed checks by
points gained per hour of work.
