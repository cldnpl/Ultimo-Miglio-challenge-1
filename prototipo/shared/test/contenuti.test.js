// The shared content of the prototypes: the chatbot's routing and the challenge's rules, checked on every change.
// Same algorithm as the apps: normalise, first matching guard, then a search in the trial registry, else the knowledge entry
// with most hits, else «nonSo».
const { test } = require("node:test");
const assert = require("node:assert");
const C = require("../contenuti.json");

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
    C.intanto.titolo, C.intanto.testo, ...Object.entries(C.ricerca).filter(([k]) => !['schema', 'fonte'].includes(k)).map(([, v]) => v), ...C.intanto.domande, ...C.suggerimenti, ...C.passi.flatMap((p) => [p.titolo, p.frase]),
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
