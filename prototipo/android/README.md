# Prossima Fermata: the Android prototype

The Android half of the prototype described in [`../README.md`](../README.md) (repository `cldnpl/Ultimo-Miglio-challenge-1`): Tappa, the
mascot, says where a new therapy is in four steps, follows it in an **Android 16 Live Update**, and answers questions
in «Chiedi a Tappa». Everything Tappa says comes from [`../shared/contenuti.json`](../shared/contenuti.json), the file
the iOS app reads too. The therapy is an example with test data («esempiomab»), and the screen says so.

## What the screens show
- **La tua cura** (main tab), top to bottom: the title and the small grey line «esempiomab · Esempio con dati di
  prova»; a card with the step's title in big type («In esame in Italia») and Tappa's sentence (`passi[].frase`) in a
  bubble that points at Tappa; Tappa standing on a four-station track (Studi, Europa, Italia, Disponibile), teal up to
  the current step; the `tempo` sentence in months («L'Europa l'ha autorizzata 7 mesi fa…», from the «Italia» step on);
  **one main button, «Cosa posso fare intanto?»**, which opens a sheet with `intanto` (the doctor, and three questions
  to bring to the visit); **one toggle, «Avvisami quando cambia»**, which starts and stops the Live Update; and, folded,
  «Come funziona il viaggio di una cura» with the eight official stops on a vertical line (passed, «Ora è qui», still
  to come) and the source. Demo controls («Passo successivo», «Ricomincia») hide in the ⋮ «Demo» menu.
- **Chiedi a Tappa** (second tab): the badge «Risposte dalle fonti ufficiali», Tappa's greeting and the suggested
  questions as big full-width buttons; short answers with «Fonte: …» in small text (the name opens the official page
  in the browser); for the guards, «Chiama il 112» (opens the dialer), «Segnala ad AIFA» (opens AIFA's page), or the
  note «Domanda da portare al medico» with the person's question. One column, text at least 17 sp.
- **On every screen**, at the bottom: «Tappa non è un medico: per ogni dubbio chiedi al medico o al farmacista. In
  emergenza chiama il 112.» with a red «Chiama il 112» button (the dialer with 112 typed; the person still decides).

## The chatbot's routing
`Instradatore.kt`, the same algorithm as the iOS app and `../shared/test/contenuti.test.js`: normalise the question
(lowercase, no accents, everything outside `a-z 0-9 % €` becomes a space, trimmed); the first guard whose pattern
matches wins; then `ricerca` («C'è una cura per…?»); otherwise the knowledge entry with the most keywords in the
question, ties to the first; otherwise `nonSo`. No model and no network in this version: the answers are the JSON's.
The live search of the trial registry (`ricerca`) is iOS only; here Tappa answers offline with where open trials are
listed (the knowledge entry `dove`), the registry as the source and the question as one for the doctor.

## The Live Update (Android 16, API 36)
`LiveUpdate.kt`: an ongoing notification in the framework's `Notification.ProgressStyle`, channel «Strada di una
cura». Four equal segments (one per step), a point where one step ends and the next begins, the progress in the middle
of the current step, Tappa (`res/drawable/tappa.xml`) as the tracker icon. Title: the step («In esame in Italia»);
text: «esempiomab · autorizzata in Europa 7 mesi fa · dati di prova»; header line: «Chiedi al tuo medico»; status-bar
chip text: the step's short name. A change of step alerts once; tapping the notification opens the app. Before
Android 16 it falls back to a plain progress notification.

Promotion (the status-bar chip) has two different specs, and the app follows both:
- **Android 16 QPR2 (API 36.1) and later:** the notification must request promotion and must not be colorized. The
  app sets the extra `android.requestPromotedOngoing` by name (`setRequestPromotedOngoing()` and the constant are not in
  the android-36 stubs) and declares `POST_PROMOTED_NOTIFICATIONS` (in the SDK's 36.1 platform; ignored before). The
  person can switch Live Updates off per app in the system settings.
- **Android 16.0 (API 36.0), the emulator image `Pixel_8_API_36`:** `Notification.hasPromotableCharacteristics()` still
  wants a colorized notification, so the app calls `setColorized(true)` on 36.0 only (not a foreground service, so the
  colour is not painted). The per-app permission is off by default and Settings has no page for it.

On the 36.0 emulator, switch it on from the shell. `161` is `setCanBePromoted` on this system image only; take the uid
from the first command:

```sh
adb shell pm list packages -U it.prossimafermata.proto              # package:… uid:10226
adb shell service call notification 161 s16 it.prossimafermata.proto i32 10226 i32 1 i32 1
adb shell dumpsys notification --noredact | grep -A3 "pkg=it.prossimafermata.proto" | grep -m1 -o "flags=[A-Z_|]*"
```

The record then carries `PROMOTED_ONGOING`, but this image's System UI draws no chip: the Live Update looks like a
regular progress notification in the shade. To show the chip in a demo, use an API 36.1 image or a phone with Live
Updates.

## Build, test, install
Android Studio's JDK and the SDK with platform 36. The versions (AGP 8.13.2, Kotlin 2.4.21, Gradle 8.14.5, Compose
BOM 2026.03.00, lifecycle 2.10.0, coroutines 1.11.0) are the ones already in this machine's Gradle cache, so the
build runs with `--offline`.

```sh
cd prototipo/android
export JAVA_HOME="/Applications/Android Studio.app/Contents/jbr/Contents/Home" ANDROID_HOME="$HOME/Library/Android/sdk"
./gradlew :app:assembleDebug :app:testDebugUnitTest --offline -q
```

- `app/build.gradle.kts` copies `../shared/contenuti.json` into a generated assets folder at every build (task
  `copiaContenuti`, wired with `androidComponents`): there is no copy of the file in this folder.
- The JVM tests read the same file: `ProveTest` runs every entry of `prove` through the Kotlin routing (one JUnit case
  each, the same cases Node checks); `LogicaTest` covers normalisation, the guards' actions, the offline `ricerca`
  answer, the forbidden phrases, the months and the current official stop.

Install and drive it from the terminal (the launch extras exist for demos and checks):

```sh
adb install -r app/build/outputs/apk/debug/app-debug.apk
adb shell pm grant it.prossimafermata.proto android.permission.POST_NOTIFICATIONS
adb shell am start -n it.prossimafermata.proto/.MainActivity --ez avvia true     # start the Live Update
adb shell cmd statusbar expand-notifications
adb shell am start -n it.prossimafermata.proto/.MainActivity --ez avanza true    # next step, notification updated
adb shell "am start -n it.prossimafermata.proto/.MainActivity --es domanda 'Posso partecipare a uno studio?'"
```

`adb shell` splits the command again on the phone: a text with spaces needs the outer double quotes and the inner
single quotes, as in the last line.

| Extra | Effect |
|---|---|
| `--ez avvia true` / `--ez ferma true` | start / stop the Live Update («Avvisami quando cambia») |
| `--ez avanza true` | next step (the Live Update follows if it is on) |
| `--ei avanzaDopo 6` | next step after 6 seconds, also with the app in the background |
| `--ez ricomincia true` / `--ei passo 3` | back to the example's step / a given step (0–3) |
| `--es schermata chat` | open the chat (`cura` for the main tab) |
| `--es domanda '…'` | open the chat and ask (quoting as above) |
| `--ez intanto true` / `--ez dettagli true` | open «Cosa posso fare intanto?» / the official stops |

## The challenge's rules, by design
No INTERNET permission, no analytics, no account, no keys. Only the step and the «avvisami» switch are saved, on the
phone; the chat is never stored. No brand or company names; the example is labelled as test data. No eligibility
judgement and no advice on medicines: those questions go to the guards, which send the person to the doctor, the
pharmacist, AIFA or the 112. The doctor and the 112 are on every screen and in the notification.

## Files
- `app/src/main/java/it/prossimafermata/proto/`: `MainActivity.kt` (launch extras), `ProtoViewModel.kt` (state),
  `Contenuti.kt` (the JSON's model), `Instradatore.kt` (routing), `Viaggio.kt` (months, current stop), `LiveUpdate.kt`.
- `…/ui/`: `App.kt` (tabs, footer, links), `LaTuaCura.kt` (main screen, sheet, details), `Chat.kt`, `Mascotte.kt` (Tappa
  drawn in Compose, with the four moods), `Tema.kt`.
- `app/src/main/res/drawable/`: `tappa.xml` (the mascot for the notification and the launcher icon), `ic_notifica.xml`
  (small icon), the tab icons.
- `app/src/test/java/it/prossimafermata/proto/`: `ProveTest.kt`, `LogicaTest.kt`.
