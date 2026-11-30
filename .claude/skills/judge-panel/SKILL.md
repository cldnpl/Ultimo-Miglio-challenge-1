---
name: judge-panel
description: Strict simulated jury on the current build, for a one-day hackathon. Three jurors plus the promoter proxy and the end user read only the real artefacts and score the five official criteria with .claude/skills/jury-score/RUBRIC.md; returns ranked, paste-ready fixes with the score now and after; the medians are posted in the team chat only, never in the repository. Run R0 on the concept, R1 at the midpoint on the running build, R2 on the pitch before the freeze, and for any big change scored with /jury-score.
---

# /judge-panel [R0 | R1 | R2]

From Roman's Bolzano judges, Naples' R0→R3 (4.8 → 7.7 → 1st place), and Turku's lesson: **same-model judges count as about one judge**; if a teammate has another model, run one juror there.

## Rules
- **The official criteria and anchors:** `.claude/skills/jury-score/RUBRIC.md`. The challenge: `docs/CHALLENGE.md`; its 10 rules: `REGOLE-CHALLENGE.md`. A broken rule means the organisers don't evaluate the project.
- **Real artefacts only:** phone-size screenshots of the running app (La tua cura, the Live Activity and Live Update on the lock screen, «Chiedi a Tappa», the registry search), the video, the slides, the README, the sources and numbers, the rules check (the gate output, or the manual pass). Never our description of them.
- **Blind:** no team or author names in the packet (`run/packets/<round>/`).
- **Case against first, then the score.** Strict about evidence, never hostile in tone: confident beats defensive; never reward disclaimers.
- **The real promoter's and jury's words outrank every simulated judge.**

## Steps
1. Packet: the rules check, phone-size screenshots of both apps (simulator, emulator or real phones), video link, slides, README, `docs/PITCH.md`, `docs/DEMO.md`.
2. Spawn in parallel:
   - `juror` A, a regulatory and medical-affairs expert (clinical trials, patient access): **Attinenza** (the 10 rules, legal risk) and **Impatto**;
   - `juror` B, a Codemotion juror: **Qualità tecnica** and **Presentazione** (clarity, completeness, use of AI);
   - `juror` C, an accessibility and design juror: **Accessibilità** from screenshots and the video only, 30 s per screen;
   - `promoter-proxy`: "would you ask for the repo before the closing? why not? anything your regulatory colleagues would stop?";
   - `user-proxy`: the people who actually meet the product (the Tuesday personas in `.claude/agents/user-proxy.md`, the GP included).
   Each juror scores all five criteria; the one it owns weighs most in the discussion.
3. Merge (notes may go in `run/judges/<round>.md`, which is git-ignored): per criterion the **median** score now and after; **one ranked fix list** (criterion, points, minutes, owner, how to verify, paste-ready text); fixes several judges agree on first.
4. Post the medians in the score table **in the team chat, in English** (once the gate script exists, it can also keep them locally). Scores never go into the repository, a PR or the CI.
5. Fix, then re-run on the fixed build, not the plan.
