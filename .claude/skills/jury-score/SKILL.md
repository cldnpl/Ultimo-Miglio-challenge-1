---
name: jury-score
description: Scores the project on the Beautiful Hack jury's 5 criteria (Challenge fit/Attinenza, Impact/Impatto, Accessibility/Accessibilità, Technical quality/Qualità tecnica, Presentation/Presentazione), each 1–10 with the anchored RUBRIC.md in this folder, after the gate on the challenge's 10 rules. Optional: run it only when someone asks for a score, not after every change or before every commit. The score table goes ONLY in the chat, in English, never into the repository, a PR or the CI.
---

# /jury-score

**Optional, on request only** (CLAUDE.md): scores the project on the five criteria the jury uses, with the same rubric
for everyone. **The scores are for the team only:** show them in the chat; never write them into a
file of the repository, a commit message, a pull request or a CI log. The repository becomes public.

## 1. Gate (2 minutes)
There is no gate script yet (`docs/PLAN.md` puts it in the first hour of the event). Until then the gate is a manual pass:
- go through the R1–R10 table in [RUBRIC.md](RUBRIC.md) on the changed files, with the official text and the
  «Prima di ogni modifica» checklist in [`REGOLE-CHALLENGE.md`](../../../REGOLE-CHALLENGE.md), plus E1–E3;
- say ✅ or ❌ for each rule in the chat. Any ❌ means the organisers would not evaluate the project: **stop, fix it,
  check again.**

Once the gate script exists, run it instead; never weaken a check to make it pass. If a check is wrong, fix the check
and say why in the chat.

## 2. Read the change, not its description
`git status`, `git diff` and `git log --stat` for the branch, then the changed files. If something visible changed,
look at it running (a phone-size screenshot at least). A feature nobody saw working scores as absent.

## 3. Score each criterion with [METHOD.md](METHOD.md), then check it against [RUBRIC.md](RUBRIC.md)
**The score is the number of the criterion's 10 checks in METHOD.md that pass, each with evidence.** Then, for each of
the five, in this order:
1. **Evidence** that exists now: file:line, a test name, a source with its date, a screenshot.
2. **The strongest objection** a strict juror would raise.
3. **The score 1–10** from the anchors. 9–10 only when *every* condition of that band is met, with evidence.

Rules:
- Gate failed → Challenge fit = 1, and the table says «NOT EVALUABLE».
- A criterion lower than last time → the change is not merged until it's fixed, unless the lead accepts the trade-off.
- Self-scores drift upwards. For big changes (a new feature, the pitch, before each judge round) run `/judge-panel`
  (independent `juror` agents with this rubric) and use the **median**.

## 4. Show in the chat
Post the score table (template at the end of RUBRIC.md) in the chat, in English, with «Before» (the last table posted
for this branch) and «After», the key evidence, the strongest open objection per criterion, the innovation lens
(outside the average) and the **next 3 fixes ranked by points gained per hour**. Once the gate script exists, it can
also keep the history locally inside `.git/` (never pushed).

A change that touches no criterion (a typo) still gets a one-line answer in the chat: «no effect on the criteria».

## Never
- a score, a scorecard or a «self-evaluation» section in README, docs, commits, PR descriptions or CI output;
- a rule-breaking example to make a point (brands, sponsors, prices, real patients), even inside the chat table.
