# Prototype: Tappa, the mascot that tracks the road of a cure (iOS Live Activity, Android Live Update, chatbot)

**Status: a technical spike written on 30 November 2026, before the event.** The event FAQ says «non puoi presentare
codice o prototipi sviluppati prima». It lives in this folder of the challenge's only branch, `ultimo-miglio`, and is shown or
reused **only if the organisers confirm it is allowed** (answer in `run/lock.md`); otherwise it stays a test of the
technology and the product is rebuilt during the hackathon.

## What it does
- **«Tappa», the mascot**, tells you where a new therapy is, like a parcel tracker, in four steps: **Studi → Europa →
  Italia → Disponibile**. The eight official stops (studies, EMA, European approval, AIFA, Gazzetta Ufficiale, Region,
  authorised centre, your doctor) and the sources are one tap away, in «Come funziona il viaggio di una cura».
- **On the lock screen and in the Dynamic Island** (iOS Live Activity) and **in the Android 16 Live Update** (a progress
  notification whose moving marker is the mascot): the step, the months since the European approval, «chiedi al tuo
  medico».
- **«Chiedi a Tappa», the chatbot:** safety guards first (emergency → 112; doses and therapy changes, diagnosis,
  eligibility, buying online → the doctor, the pharmacist or AIFA), then short answers from a knowledge base built on
  the organisers' resources, with the source. On iPhones with Apple Intelligence an on-device model rephrases the
  answer from that note only; its text is checked (no forbidden phrase, no number that isn't in the note) and falls
  back to the note. Nothing leaves the phone.
- **«C'è una cura per…?» searches the open trials** (iOS): the on-device model turns the person's words into the standard
  medical term in English (MeSH), the app asks the public ClinicalTrials.gov API for studies that are recruiting or about
  to, and answers with the number in Italy, the countries elsewhere and the nearest centre to the region named in the
  question, then «se uno studio fa per te lo decide il tuo medico». Only the illness's English name leaves the phone;
  sponsors and titles are never requested. Known limit: the on-device model is weak on rare medical terms; a stronger
  model for this one step is the next decision. Tomorrow's version searches a snapshot on the phone instead.
- **The example uses test data:** active ingredient «esempiomab», dates invented, labelled «Esempio con dati di prova».

## UX rules (both platforms): simple and clear first
1. **The main screen answers one question, «A che punto è la cura?», in one plain sentence** said by Tappa, with the
   step's title in big type (for example «In esame in Italia»).
2. **Four steps, like a parcel tracker** (`passi` in the JSON), with the mascot on the current one. No agency names,
   no «rimborso», no «mediana» on the main screen: those words live in the details.
3. **One main button: «Cosa posso fare intanto?»** → the doctor (`intanto`: one sentence and three questions to bring
   to the visit). **One secondary action: «Avvisami quando cambia»** (the Live Activity or Live Update).
4. **Time in months, not days:** «L'Europa l'ha autorizzata 7 mesi fa. In Italia di solito ci vuole poco più di un
   anno.» (`tempo`, shown from the «Italia» step on).
5. **Details collapsed:** «Come funziona il viaggio di una cura» opens the eight official stops and the source.
6. **The example label is small and grey** under the title; demo controls hide in a «Demo» menu, never on the screen.
7. **Chat:** big question buttons first, short answers, the source in small text, and «Tappa non è un medico… 112»
   always at the bottom.
8. Text at least 17 pt, strong contrast, one column, everything within reach of one thumb.

## Shared content, one source of truth
[`shared/contenuti.json`](shared/contenuti.json): the stops, the mascot's lines, the guards (regular expressions on
normalised text), the forbidden phrases, the knowledge base with sources, the suggested questions and the test
questions. Both apps load the same file; `node --test prototipo/shared/test/` checks the routing and the challenge's
rules on it.

Routing algorithm (identical on every platform): normalise the question (lowercase, no accents, every character
outside `a-z 0-9 % €` becomes a space, trimmed); the first guard whose pattern matches wins; then the registry-search pattern (`ricerca`: «C'è una cura per…?»),
which on iOS searches ClinicalTrials.gov live and on Android, offline for now, says where open trials are listed and
marks the question «Domanda da portare al medico»; otherwise the knowledge entry whose keywords (normalised the same
way) appear most often in the question, ties to the first; otherwise «nonSo». The same test questions run in Node
(`prototipo/shared/test/`), in the iOS app (`-autotest YES`) and in the Android JVM tests.

## The mascot (same on both platforms)
An original character: a small round metro car seen from the front. Body: rounded rectangle, teal `#0E7C66` with a
lighter top `#14A085`; two big square-rounded white windows as eyes with dark pupils `#1F2937`; a small smile; pink
cheeks `#F7A1A1`; a dark pantograph on top `#374151`; two dark wheels under the body. Moods by step (`umore`): `pensiero`
(pupils up), `attesa` (neutral), `viaggio` (neutral, small motion lines), `festa` (closed happy eyes, big smile).

## Run it
- iOS (Xcode 26 or later, XcodeGen): `cd prototipo/ios && xcodegen generate && open ProssimaFermata.xcodeproj`.
  Launch arguments for demos: `-avviaLive YES` starts the Live Activity, `-avanzaDopo 6` moves to the next step after
  6 seconds even in the background (the Dynamic Island shows the alert), `-schermata chat` opens the chatbot,
  `-domanda "…"` asks a question, `-autotest YES` runs the test questions and prints the results.
- Android (Android Studio, compileSdk 36): see `android/README.md`.
