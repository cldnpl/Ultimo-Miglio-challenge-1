---
name: day-kickoff
description: The first 45 minutes of a one-day Beautiful Hack (Tue 1 Dec «Cure più veloci e sicure», Wed 2 Dec «Long Life Hack»). Turns the promoter's briefing into run/brief.md, picks the track with one either/or question, and locks the hard constraints in writing. Use right after the briefing.
---

# /day-kickoff tuesday | wednesday

Ported from The Big Hack's bighack-kickoff (Naples, 1st place), squeezed into one day. Rule that won Naples: **decide by T+0:45, then stop all work on the alternatives.**

1. **Briefing → `run/brief.md`** (pre-filled from the official pages; the challenge and the five criteria are in `docs/CHALLENGE.md`, the 10 rules in `REGOLE-CHALLENGE.md`, the anchors in `.claude/skills/jury-score/RUBRIC.md`; add what the briefing says that isn't there):
   - the promoter's challenge text, verbatim, and their **exact phrases** (they open and close the pitch, credited to «il team della challenge», never to a company name: challenge rule 2);
   - **how the winner is decided**: the five criteria are published (no weights); ask what they look at first and in what order (demo, video, slides, repo), and whether the video is required and how long. This decides where the last hours go;
   - **the FAQ rule** «non puoi presentare codice o prototipi sviluppati prima»: ask the organisers what counts as allowed preparation, and write the answer in `run/lock.md` as «Codice pre-hackathon: chiarito — …»;
   - schedule: checkpoints, submission time, pitch length; deliverables and language.
2. **Tuesday:** the track is «Ultimo Miglio» (this repository). The preparation is in `docs/PLAN.md` and `docs/SOURCES.md`; the pre-event prototype in `prototipo/` is used only if the organisers allow it (ask first). Run `/stand-question prep` to settle the focus among the three needs. **Wednesday:** kit 3 data (65+ vaccines, screening ages) if it was prepared; otherwise run `data-scout` in the first 20 minutes.
3. **Ask "do we have a base and the skills for this?" before "is the idea good?"** (Naples lost 3 h on a track with no base).
4. **Lock the hard constraints in `run/lock.md`**: the 10 challenge rules (`REGOLE-CHALLENGE.md`; the gate script is written in the first hour and runs on every commit), device (a web app for phones, offline), on device / no keys, official data only, Italian UI. They keep scope small and become pitch points. Run `/jury-score` once and post the day's starting scores in the team chat.
5. **Roles, said out loud:** Nima = lead + design + the phone-test loop + pitch; one integration owner (Lorenzo?); Rodrigo = visuals and slides; the others own named files. Branch only from the current `ultimo-miglio`.
6. Message the team the lock in 3 lines.
