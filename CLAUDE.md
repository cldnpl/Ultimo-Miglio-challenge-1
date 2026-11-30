# Ultimo Miglio: notes for Claude Code and the team

Branch `ultimo-miglio`: the team's project for the challenge «Ultimo Miglio: la cura a portata di mano» (The Beautiful
Hack 2026, hackathon «Cure più veloci e sicure», 1 December 2026, Rome). **It is the only branch of this project: everything for this challenge lives here.** It has its own history and shares no commit
with `main`, where FarmacoSicuro (the other challenge) lives. Never merge one into the other; never copy code from `main`.

## Rule no. 0: the event FAQ on code written before the hackathon
Event FAQ: «Il progetto vero e proprio però nasce durante l'hackathon, quindi non puoi presentare codice o prototipi
sviluppati prima». The prototype in `prototipo/` was written on 30 November 2026, before the event, by the team's
choice. Ask the organisers at 9:00 whether it can be shown (`run/brief.md`, question 1) and write the answer in
`run/lock.md`. If the answer is no, it stays a technical test and what is shown is rewritten during the event.

## Rule no. 1: every change is scored
After every change (code, data, UI text, docs, pitch, demo) and before every commit, run `/jury-score`
(`.claude/skills/jury-score/`): the 10 rules first, then the jury's five criteria from 1 to 10 with the anchored rubric.
**The scores go in the team chat only, in English. Never in the repository, a commit, a pull request or a CI log:**
the repository becomes public.

## The challenge's 10 rules (one broken rule = the project is not evaluated)
Official text, translation and what each rule means for this project: [`REGOLE-CHALLENGE.md`](REGOLE-CHALLENGE.md).
Read it before you start. The five most likely to bite here:
- **2. Senza marchi:** the active ingredient or «farmaco sperimentale» plus the trial's official code. Never a
  commercial medicine name, never a company. Registries list sponsors (often pharmaceutical companies, the promoter
  included): sponsor fields are dropped at import, and titles are filtered for brand names and company drug codes.
- **7. Non diagnostiche:** never assess whether a person fits a trial. A trial's criteria become questions for the
  doctor; the only filters are the illness the person picks, the place and the distance.
- **8. Accanto al medico:** every screen leads to the doctor (or the trial's centre, or the SSN services); 112 in an
  emergency.
- **4. Nel rispetto delle regole:** explain the official stages and the legal routes (trials, compassionate use, law
  648/96, the AIFA 5% fund), all of them through the doctor or the treating centre. No shortcuts.
- **10. Dati aperti o sintetici:** official open data only ([`docs/SOURCES.md`](docs/SOURCES.md)); people and documents
  in the demo are synthetic; what the person picks stays on the device.

## Working here
- The plan for the day: [`docs/PLAN.md`](docs/PLAN.md). The challenge, verbatim: [`docs/CHALLENGE.md`](docs/CHALLENGE.md).
- User-facing text in plain Italian with short sentences; team documents in English (part of the team doesn't read Italian).
- Never write the promoter's or the partners' names anywhere in the repository (rule 2), team notes included.
- Commits carry no AI co-author or «Generated with» lines. Add files by path, never with `git add -A`: a clone that was
  on `main` still holds FarmacoSicuro's untracked build folders.
