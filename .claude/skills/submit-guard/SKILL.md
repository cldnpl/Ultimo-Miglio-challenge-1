---
name: submit-guard
description: Freeze and submission routine for the last 45 minutes of each day. Writes the order file (what's left, in order, each item with how to verify it), runs the live checks, and protects the demo from last-minute breakage.
---

# /submit-guard

Modelled on Rilievo's NEXT.md and Naples' Sunday morning.

1. **Freeze at T−0:30.** After that: no features, no prompt changes, no data rebuilds. Never save a live config from a stale tab or a second machine.
2. Write `run/ORDER.md`: each remaining step, who, the exact command or click, how to verify it, the time; the submission form fields with their final values; "after the deadline nobody touches anything".
3. **Live checks:**
   - the rules gate passes (the 10 challenge rules) and every number in the README and the slides has its source and date;
   - the GitHub repository is **public** with the non-commercial `LICENSE` (rule 3) and holds only code written during the event (FAQ: no `main` history from before 1 December); the last `/jury-score` table was posted in the team chat (scores never in the repository);
   - the judge link (the web app) opens in a private window, on a phone, with no login, and the first screen explains itself;
   - the backup video plays offline; its first 10 seconds carry the idea; airplane mode and Focus on, final name everywhere;
   - the repo has no keys, no `.env`, no real health or personal data, only synthetic people and documents; the README follows the product-first pattern (Jälki / Befundlink): the hook, try it, how it works, sources, AI, synthetic today;
   - **the demo works without us in the room.**
4. **Claims:** every claim on the slides and the form has its source and date, or was verified by hand. Anything else comes out.
5. Submit with 15 minutes to spare. Screenshot the confirmation into `run/submitted-<day>.png`. Message the team.
