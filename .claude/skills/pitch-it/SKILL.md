---
name: pitch-it
description: Write and rehearse the Italian pitch and slides. A 3-minute talk, at most 6 slides, one live demo moment and Q&A, built on Roman's jury-psychology rules, the challenge's own words and the legal-by-design story, scored on the jury's «Presentazione» criterion. The script lives in docs/PITCH.md and the demo in docs/DEMO.md, both written on the day. Draft at the midpoint, finish before the freeze.
---

# /pitch-it [draft | slides | rehearse]

The script lives in `docs/PITCH.md` (between `<!-- copione -->` markers; at most 450 words = 3:00), the demo and the
backup video in `docs/DEMO.md`. Both are written on 1 December. After any change run `/jury-score`: «Presentazione» is
one of the five criteria (`.claude/skills/jury-score/RUBRIC.md`).

## Rules (PLAYBOOK, evidence-backed)
- **The challenge rules apply to the pitch too** (`REGOLE-CHALLENGE.md`): no commercial medicine names (say the active
  ingredient, or «un farmaco sperimentale»), no company, **not even the promoter, the partners or a trial's sponsor**,
  no prices, no real patients, no promise of eligibility («potresti entrare in questo studio» is forbidden; «il tuo
  medico può dirti se fa per te» is right). A slide that breaks a rule can get the project excluded.
- **The jury is non-technical.** The value lands in seconds; the deep tech is for the repo and Q&A.
- **Confident, never defensive.** A risk is answered by a mechanism, said as a strength. No disclaimer between the two strongest moments.
- **One concrete, sensory moment beats any statistic.** Planned: *a juror scans the doctor-sheet QR with their own
  phone and the trial codes, the questions and the registry links appear; nothing went through a server.*
- **Use the challenge's own words** («si può cambiare il modo in cui le informazioni arrivano alle persone», «sempre
  insieme al medico», «la cura a portata di mano») and, after the stand talk, the promoter's exact phrases from
  `run/stand/`, credited to «il team della challenge», never to a company name.
- **Never lead with a generated number.** Lead with the person or an official fact: «circa 393 giorni» (EFPIA,
  W.A.I.T. 2025: the median for Italy). Our own numbers (trials recruiting in Italy on the snapshot date, readability)
  go in «come sappiamo che funziona», each with its source and date.
- **The organisers' resources are our evidence** (all nine, `docs/CHALLENGE.md`): W.A.I.T. for the wait,
  ClinicalTrials.gov for the trials, «La ricerca siamo noi» for what a trial is, and AIFA, the Ministry and D.Lgs.
  17/2014 for the bridge to the sister challenge: «una cura nuova non si compra online».
- **Legal by design is a pitch point, not small print:** sponsor-blind, the doctor decides, no eligibility, no medicine
  suggestions, nothing leaves the phone, every sentence traceable to the registry, the 10 rules checked on every change.
- Put the product's evidence in the repo (sources, numbers), never the team's jury scores (those stay in the chat); lead the page with the product.

## Name
Chosen at the kickoff on 1 December (candidates in `docs/PLAN.md`), checked against existing trademarks, then one
spelling everywhere: app, slides, README, video.

## draft (3:00)
1. **0:00–0:20 Hook:** the person and the wait: «Il medico le ha detto: ci sono studi. Ma dove? E come ci arriva?»;
   «circa 393 giorni» for a new medicine approved in Europe to reach Italy.
2. **0:20–0:45 Who and today:** the synthetic persona from `docs/PLAN.md`; today the registries are in English, written
   for specialists, under company names; documents and trips are hers to sort out alone.
3. **0:45–2:00 Live demo** (`docs/DEMO.md`): illness and place → the trials near her in plain Italian → a sentence →
   its line in the registry → «Cosa chiedere al medico» → the doctor sheet → **a juror scans the QR** → if time, the
   stops of a therapy and the renewal reminder. Backup video ready on the same laptop.
4. **2:00–2:30 How we know it works:** official data with the snapshot date, sponsor and brand filters tested on the
   whole dataset, every sentence traceable, readability measured, nothing leaves the phone.
5. **2:30–3:00 Tomorrow and close:** zero running cost for all of Italy; patients' associations, GPs, regions;
   «nessun marchio, nessuna idoneità, solo fonti ufficiali, e il medico sempre»; close in the challenge's words.

## slides
At most 6, Italian, outline in `docs/PITCH.md`. Every number has its official source and date in the speaker notes.
Run `italian-editor` on all text, then `/jury-score`.

## rehearse
Time it aloud twice; cut anything over 3:00. `pitch-coach`: the hostile questions (the model answers go in
`docs/PITCH.md`). One main speaker; the coder who built it answers technical Q&A.
