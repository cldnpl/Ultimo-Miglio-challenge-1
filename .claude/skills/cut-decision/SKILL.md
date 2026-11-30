---
name: cut-decision
description: The midpoint scope cut of a one-day hackathon (about T+3:30). Ranks every open feature by criterion points per hour left, cuts everything that can't run end to end before the video slot, and writes one decision the team doesn't reopen.
---

# /cut-decision

Bolzano's 12:30 cut saved the day; Naples lost hours to features that never merged. In one day there is no night to recover.

1. List every feature in progress or planned.
2. For each: which of the jury's five criteria it moves and by how much (0–3 each, `.claude/skills/jury-score/RUBRIC.md`), hours to working end to end including integration, risk of failing live, and any risk to the 10 challenge rules (`REGOLE-CHALLENGE.md`, the gate).
3. **Keep** what's on the path of the one demo moment and the promoter's stated problem. **Cut** what only shows in slides, depends on anything not yet working, or needs more than half the remaining time.
4. Rules: cut, don't shrink (a half-built feature costs clarity); **never cut the backup video, the README or the judge link**; a cut feature becomes one "next step" sentence, never a mock on screen.
5. Write `run/cut.md` (KEEP with owner and done-by time, CUT with a one-line reason, the time the video is filmed) and add it to `run/lock.md`. Message everyone.
