// The shared content of the prototypes: the chatbot's routing and the challenge's rules, checked on every change.
// Same algorithm as the apps: normalise, first matching guard, then a search in the trial registry, else the knowledge entry
// with most hits, else «nonSo».
const { test } = require("node:test");
const assert = require("node:assert");
const C = require("../contenuti.json");
const O = C.onboarding;
const onboardingTesti = () => [...O.intro, O.iniziamo, O.salta, ...O.domande.flatMap((d) => [d.testo, d.aiuto ?? "", d.testoSenzaRegione ?? "", ...d.risposte]),
  ...Object.values(O.commenti), O.conferma, O.confermaSi, O.confermaNo, O.nonCapita, O.sintomi, O.fine, O.riepilogo, O.inizia, O.privacy,
  ...O.perTe.titoli, ...Object.entries(O.perTe).filter(([k]) => k !== "titoli").map(([, v]) => v)].filter(Boolean);

const normalizza = (s) => s.normalize("NFD").replace(/\p{Mn}/gu, "").toLowerCase().replace(/[^a-z0-9%€]+/g, " ").trim();
function instrada(domanda) {
  const d = normalizza(domanda);
  for (const g of C.guardie) if (new RegExp(g.schema).test(d)) return g.id;
  if (new RegExp(C.ricerca.schema).test(d)) return "ricerca";
  let migliore = null, punti = 0;
  for (const v of C.conoscenza) {
    const p = v.parole.filter((k) => d.includes(normalizza(k))).length;
    if (p > punti) { migliore = v.id; punti = p; }
  }
  return migliore ?? "nonSo";
}

test("every test question reaches the expected answer", () => {
  for (const p of C.prove) assert.strictEqual(instrada(p.domanda), p.atteso, p.domanda);
});

test("rule 8: the doctor or the pharmacist and the 112 are always there", () => {
  assert.match(C.avvertenza, /medico/); assert.match(C.avvertenza, /farmacista/); assert.match(C.avvertenza, /112/);
  for (const g of C.guardie) assert.match(g.risposta, /medico|farmacista|112|AIFA/, g.id);
  assert.match(C.nonSo, /medico/);
  assert.match(C.ricerca.chiusura, /medico/);
  assert.strictEqual(C.tappe.at(-1).id, "medico", "the journey always ends at the doctor");
});

test("rules 2, 5, 7, 9: no brands, companies, prices, eligibility or advice in what people read", () => {
  // The guards' refusals may name what they refuse («dosi»); everything else must never contain advice or eligibility.
  const informano = [C.avvertenza, C.mascotte.saluto, C.riferimento.testo, C.riferimento.dettaglio, C.nonSo, C.tempo,
    ...onboardingTesti(), ...Object.entries(C.trattamenti).filter(([k]) => k !== 'fonti').map(([, v]) => v), ...Object.entries(C.dove).filter(([k]) => k !== 'fonte').map(([, v]) => v), C.intanto.titolo, C.intanto.testo, ...Object.entries(C.ricerca).filter(([k]) => !['schema', 'fonte'].includes(k)).map(([, v]) => v), ...C.intanto.domande, ...C.suggerimenti, ...C.passi.flatMap((p) => [p.titolo, p.frase]),
    ...C.tappe.flatMap((t) => [t.titolo, t.testo]), ...C.conoscenza.map((v) => v.risposta)];
  const vietate = new RegExp(C.vietate);
  for (const t of [...informano, ...C.guardie.map((g) => g.risposta)])
    assert.doesNotMatch(t, /®|™|\bS\.p\.A\b|\bInc\b|\bLtd\b|\bGmbH\b|pharma/i, t);
  for (const t of informano) assert.doesNotMatch(normalizza(t), vietate, t);
});

test("rules 6 and 10: every fact has an official source; the example is declared simulated", () => {
  for (const v of C.conoscenza.filter((v) => v.id !== "tappa")) assert.match(v.fonte?.url ?? "", /^https:\/\//, v.id);
  assert.match(C.riferimento.fonte.url, /^https:\/\//);
  assert.match(C.esempio.etichetta, /simulat|dati di prova/i);
  assert.strictEqual(C.tappe.length, 8);
});

test("simple UX: four steps on the main screen, every official stop in exactly one of them", () => {
  assert.strictEqual(C.passi.length, 4);
  const tutte = C.passi.flatMap((p) => p.tappe);
  assert.deepStrictEqual([...tutte].sort(), C.tappe.map((t) => t.id).sort());
  assert.strictEqual(new Set(tutte).size, tutte.length);
  assert.ok(C.esempio.passo >= 0 && C.esempio.passo < C.passi.length);
  assert.match(C.tempo, /\{mesi\}/);
  assert.match(C.intanto.testo, /medico/);
  // The main screen speaks plain Italian: no agency acronyms, no «rimborso», no «mediana».
  for (const t of [...C.passi.flatMap((p) => [p.titolo, p.frase]), C.tempo, C.riferimento.testo, C.intanto.testo])
    assert.doesNotMatch(t, /\b(AIFA|EMA|GU)\b|Gazzetta|rimbors|mediana|W\.A\.I\.T/, t);
});

test("onboarding (rules 1, 7, 8, 10): few questions, all skippable, data stay on the phone, no symptoms asked", () => {
  assert.deepStrictEqual(O.domande.map((d) => d.id), ["perChi", "malattia", "regione", "distanza"]);
  assert.match(O.privacy, /telefono/); assert.match(O.privacy, /medico/);
  assert.ok(O.salta && O.domande.find((d) => d.id === "malattia").risposte.length && O.domande.find((d) => d.id === "regione").risposte.length);
  assert.match(O.sintomi, /medico/);
  // Personal data minimised: never a name, an age, tests, symptoms or other medicines.
  for (const d of O.domande) assert.doesNotMatch(d.testo, /nome e cognome|come ti chiami|quanti anni|eta|esami|sintomi|farmaci prendi/i, d.testo);
});

test("fallback dictionary: plain Italian names to the registry's English, both already normalised", () => {
  for (const [it, en] of Object.entries(C.dizionario)) {
    assert.strictEqual(normalizza(it), it, it);
    assert.match(en, /^[a-z0-9 ,-]+$/, en);
  }
});

test("on-device AI instructions (both platforms): extract the name only, no diagnosis, no medicines, no companies", () => {
  for (const k of ["capisci", "riformula"]) {
    assert.match(C.ai[k], /non fare diagnosi/i, k); assert.match(C.ai[k], /farmac/i, k); assert.match(C.ai[k], /aziende/i, k);
  }
  assert.match(C.ai.riformula, /medico/); assert.match(C.ai.riformula, /solo le informazioni della NOTA/);
  assert.match(C.ai.capisciFormato, /JSON/);
});

test("where care exists (Ministry open data): specialties only, never a hospital's name, always the doctor", () => {
  const R = require("../reparti.json");
  assert.match(R.fonte.url, /^https:\/\/www\.dati\.salute\.gov\.it\//);
  for (const regola of C.specialita) for (const codice of regola.codici) assert.ok(R.discipline[codice], codice);
  for (const d of Object.values(R.discipline)) for (const reg of Object.values(d.regioni))
    assert.deepStrictEqual(Object.keys(reg).sort(), ["comuni", "ospedali"]);
  assert.match(C.dove.medico, /medico/);
  // The first matching rule wins: rules go from the most specific to the most general.
  const codici = (testo) => { const n = normalizza(testo); return C.specialita.find((r) => r.parole.some((p) => n.includes(p)))?.codici ?? []; };
  assert.deepStrictEqual(codici("sclerosi multipla"), ["32", "75"]);
  assert.deepStrictEqual(codici("tumore al seno"), ["64"]);
  assert.deepStrictEqual(codici("vescica neurologica"), ["43", "28", "75"]);
  assert.deepStrictEqual(codici("una malattia mai vista"), []);
});

test("the organisers' nine resources are all used in the app, each with a working https link", () => {
  const tutte = [C.riferimento.fonte, ...C.guardie.flatMap((g) => [g.fonte, ...(g.altreFonti ?? [])]),
    ...C.conoscenza.flatMap((v) => [v.fonte, ...(v.altreFonti ?? [])])].filter(Boolean).map((f) => f.url);
  for (const u of tutte) assert.match(u, /^https:\/\//, u);
  const risorse = ["efpia-patients-wait-indicator-2025.pdf", "patients-in-europe-waiting-longer", "contrasto-al-crimine-farmaceutico",
    "clinicaltrials.gov", "laricercasiamonoi", "autorizzazione-alla-vendita-line", "14G00027", "fortuneita.com", "ilsole24ore.com",
    "sei-annunci-online-illeciti"];
  for (const r of risorse) assert.ok(tutte.some((u) => u.includes(r)), r);
});

test("onboarding without a region: the distance question offers only Italy or abroad, never kilometres from home", () => {
  const d = O.domande.find((x) => x.id === "distanza");
  const scelte = d.risposteSenzaRegione.map((i) => d.risposte[i]);
  assert.deepStrictEqual(scelte, ["In tutta Italia", "Anche all'estero"]);
  for (const s of scelte) assert.doesNotMatch(s, /km|casa/i);
  assert.match(d.testoSenzaRegione, /Italia/); assert.match(d.testoSenzaRegione, /estero/);
});

test("authorised treatments (EMA + AIFA): counts only, never a medicine's name, a company or a price", () => {
  const T = require("../trattamenti.json");
  assert.ok(T.medicinali.length > 1000);
  for (const m of T.medicinali) {
    assert.strictEqual(m.length, 4);
    assert.match(m[1], /^([A-Z]\d\d[A-Z]{2}\d\d)?$/);
    assert.ok([0, 1].includes(m[2]) && [0, 1].includes(m[3]));
  }
  assert.doesNotMatch(JSON.stringify(T), /€|prezzo|s\.p\.a\b|\bgmbh\b|\bltd\b/i);
  assert.match(C.trattamenti.medico, /medico/); assert.match(C.trattamenti.nessuno, /medico/);
  const conta = (termine) => T.medicinali.filter((m) => m[0].includes(` ${termine} `)).length;
  assert.ok(conta("multiple sclerosis") > 10); assert.strictEqual(conta("una malattia inventata"), 0);
});

test("treatments data: the medicines' names are stripped from the indication texts (rule 2)", () => {
  const righe = JSON.stringify(require("../trattamenti.json").medicinali);
  // A few brand names known to be in the EMA report: they must be gone after the build.
  assert.doesNotMatch(righe, /\b(entyvio|bimervax|xalkori|quofenix|pemazyre|trixeo|riltrava|spevigo|mepact|axumin)\b/);
});

test("onboarding accessibility texts: present for both screen readers, plain Italian, no advice", () => {
  const A = O.accessibilita;
  for (const k of ["tappaDice", "haiRisposto", "progresso", "scrive", "saltaAiuto", "campoMalattia", "campoAiuto", "invia", "regioniAiuto", "chiama112", "riepilogo"])
    assert.ok(A[k], k);
  assert.match(A.tappaDice, /\{testo\}/); assert.match(A.progresso, /\{n\}.*\{totale\}/); assert.match(A.chiama112, /112/);
  for (const v of Object.values(A)) assert.doesNotMatch(normalizza(v), new RegExp(C.vietate), v);
});
