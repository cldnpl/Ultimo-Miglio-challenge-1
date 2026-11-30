# Official sources for «Ultimo Miglio», checked on 30 November 2026

What each source offers, how to get it, its licence and freshness, and what we must drop to respect the rules
([`REGOLE-CHALLENGE.md`](../REGOLE-CHALLENGE.md)). Checked by hand today with downloads and API calls in a scratch
folder; nothing here is product code. All numbers are from 30 November 2026.

**The organisers' useful resources:** all nine are used. What each one says and where it goes:
[`CHALLENGE.md`](CHALLENGE.md). The ones that carry data or facts we use are detailed below.

## Trials open in Italy (needs 1 and 2)

### ClinicalTrials.gov API v2: the live source for «open now»
- Endpoint `https://clinicaltrials.gov/api/v2/studies`: JSON, no key. Data timestamp on 30/11: 2026-11-27
  (`/api/v2/version`). It is one of the organisers' useful resources.
- **4,092** studies with overall status «recruiting» and a site in Italy (`query.locn=Italy&filter.overallStatus=RECRUITING`);
  **2,261** of them interventional (`query.term=AREA[StudyType]INTERVENTIONAL`); 4,673 including «not yet recruiting».
- Each site has facility, city, **its own status** and **coordinates**: in a 50-study sample, 223 of 251 Italian sites
  were recruiting and 248 had `geoPoint` (latitude and longitude), so the distance can be computed on the phone.
- Fields we use: `NCTId`, secondary ids (EU CT and EudraCT numbers), `BriefTitle`, `Phase`, `Condition`,
  `LocationFacility`, `LocationCity`, `LocationStatus`, `LocationGeoPoint`, `BriefSummary`, `EligibilityCriteria` (shown
  as questions for the doctor, never matched against the person: rule 7).
- **Dropped at import (rule 2):** `LeadSponsorName`, collaborators, sponsor contacts. Titles and summaries are filtered
  for commercial medicine names and company drug codes.
- Caveats: the text is in English, so it needs a plain-Italian rewrite with every sentence linked to its source. The
  terms page did not render for us: read https://clinicaltrials.gov/about-site/terms-conditions in a browser on the day
  and add the attribution it asks for.

### CTIS, the EU Clinical Trials Information System (https://euclinicaltrials.eu/)
- The official EU register (Regulation 536/2014). Search on the web, with a **CSV export per search** («Download
  results»); no documented public API or bulk download. Sites per trial under «Locations and contact points».
- Use: the EU CT number and link for each trial, and a cross-check of the Italian trials. Lay summaries not confirmed.

### AIFA, clinical-trial open data (OsSC)
- https://www.aifa.gov.it/sperimentazioni-cliniche → `https://drive.aifa.gov.it/farmaci/sc_approvate.zip` (also
  `sc_concluse.zip`, `sc_non_approvate.zip`, `glossario_etichette.csv`). CSV separated by `;`, UTF-8.
- `sc_approvate`: 12,105 rows (one per trial and site): **1,443 trials, 511 sites**, AIFA approvals from 2018-07-02
  to **2024-10-01**; the file inside the ZIP is dated 3 January 2025. **Frozen since the move to CTIS: not usable for
  «open now».** AIFA's own note: approval «non comporta che l'arruolamento sia al momento attivo sul territorio Nazionale».
- Useful for: the illness in plain Italian (`CONDIZIONE_CLINICA`, filled for 1,407 trials), Italian titles,
  therapeutic areas, sites by region (a vocabulary for the illness picker).
- **Dropped (rule 2):** `PROMOTORE`, `CONTATTO_PROMOTORE`, `RICHIEDENTE`.
- Licence: AIFA's open data are CC BY 4.0, «con l'obbligo di citare la fonte» (https://www.aifa.gov.it/open-data); that
  page does not name these files explicitly.

## The stages of a new therapy (need 1)

### EMA, medicine data
- https://www.ema.europa.eu/en/medicines/download-medicine-data: XLSX tables updated overnight (authorised medicines,
  opinions, orphan designations, shortages and more).
- Reuse is allowed, commercial use included, «provided that EMA is always acknowledged as the source»; the EMA logo is
  not allowed (https://www.ema.europa.eu/en/about-us/legal-notice).
- **Use the active substance, never the medicine's name**: the name is a brand (rule 2).

### Gazzetta Ufficiale
- AIFA's determinations (price and reimbursement, inclusion in the 648 list) are published there; the 648 lists link
  each one. The dates of the «strada di una cura» come from these acts, always cited.

### AIFA: the legal routes while waiting (need 2), always through the doctor
| Route | What it is | Who asks | Source |
|---|---|---|---|
| Law 648/96 | Medicines paid in full by the SSN when there is no valid alternative, for the listed indications | the treating doctor prescribes it for a listed indication | https://www.aifa.gov.it/legge-648-96: CSV (`;`, Windows-1252, 3 header lines), **197** entries plus **94** for rare diseases, updated 25/11/2026; columns: link to the determination, correction, active ingredient, indication, Gazzetta Ufficiale |
| Compassionate use | DM 7 settembre 2017: a medicine still under study, for a patient with no valid alternative | «formulata dal medico», with the opinion of the centre's ethics committee | https://www.aifa.gov.it/farmaci-a-uso-compassionevole |
| AIFA 5% fund | Orphan medicines for rare diseases, and medicines awaiting marketing for serious conditions (law 326/2003) | the reference centres treating the patient, through the «Gestionale Fondo 5%»; «La prescrizione del trattamento è di esclusiva responsabilità del medico curante» | https://www.aifa.gov.it/fondo-nazionale-aifa |
| Innovative medicines | The list of medicines with recognised therapeutic innovativeness | (information only) | https://www.aifa.gov.it/farmaci-innovativi: ODS, updated periodically |

Every row shown to people names the active ingredient only: check it before showing it (rule 2).

## Centres and services (needs 2 and 3)
- **Ministry of Health open data** (https://www.dati.salute.gov.it/): IODL 2.0 licence, CSV (some datasets also JSON or
  XML). Hospitals, local health authorities (ASL), beds: pick the dataset on the day (the catalogue list did not
  render for us).
- **European Reference Networks** for rare diseases: «1,606 specialised centres located in 375 hospitals» (October
  2025); ZIP files of members per country. «Individual patients cannot directly access ERNs»: the doctor refers them.
- **OpenStreetMap** (ODbL) for maps and directions, with the attribution on screen.

## The wait for a new medicine (need 1, the pitch)
EFPIA Patients W.A.I.T. Indicator 2025, an organisers' resource, read in full on 30 November:
- Cohort: 168 innovative medicines with central EU marketing authorisation in 2021–2024, 36 countries, data correct to
  5 January 2026.
- Time to availability: the days between marketing authorisation and the date of availability to patients. For Italy,
  the availability date is «the first date of availability on the public reimbursement list» (appendix).
- **Italy: 393 days** (median; 10th fastest of 36, p. 18) and **79%** of the 168 medicines available (3rd, p. 12).
  Europe: 532 days (median), 597 days (mean), 45% available; oncology 598 days and orphan medicines 525 days (European
  medians, p. 27 and p. 36).
- «Limited availability» in Italy: no reimbursement decision yet, but the medicine is dispensed «generally, via hospital
  for a specific subpopulation, subject to medical advice», at no cost to the patient (appendix). «Cosa puoi fare
  intanto, con il medico» explains these routes.
- Say «circa 393 giorni»: the challenge page writes «in media», the report gives a median.

## The trials, measured (the map and the pitch)
From the registry data of 27 November 2026, computed on 30 November in a scratch folder (recompute on the day):
- 2,228 interventional trials recruiting in Italy, with 7,269 recruiting sites; 1,098 trials (49%) with a company as
  lead sponsor; 622 with an EU CT number.
- Sites by area: North-West 39.9%, North-East 21.1%, Centre 23.7%, South 11.0%, Islands 4.4% (82 sites without a
  resolved region). 771 trials recruit only in the North.
- Trials with a recruiting site in each region: Lombardia 1,138, Lazio 754, Emilia-Romagna 592, Toscana 420, Veneto
  411, Piemonte 370, Campania 362, Sicilia 226, Puglia 208, Liguria 203, Friuli-Venezia Giulia 156, Marche 108, Umbria
  80, Sardegna 50, Abruzzo 36, Trentino-Alto Adige 34, Calabria 33, Molise 11, Basilicata 7, Valle d'Aosta 1. A trial
  with sites in several regions counts in each.
- Method: site city → region with ISTAT's list of Italian municipalities (open data), plus a small alias table for
  English city names; the area shares are of sites with a resolved region.

## Explaining trials: «La ricerca siamo noi»
- https://laricercasiamonoi.accademiadeipazienti.org/: a single page run by the Accademia del Paziente Esperto EUPATI with
  patient associations and research centres. Sections: «Dentro la ricerca» (what clinical research is, phases 1 to 4,
  how patients are protected, «Come partecipare agli studi clinici», patient involvement), video series, testimonies,
  infographics.
- Facts we use: phase 1 with healthy volunteers, «tra 20 e 80»; phase 2 with patients, «tra 100 e 200»; phase 3 with
  thousands; the placebo; informed consent explained by the doctor; the right to withdraw «in qualsiasi momento»;
  «Spesso sono i medici che informano i pazienti sull'esistenza di studi clinici»; the EU portal (CTIS) as a route.
- We write «Che cos'è uno studio clinico» in our own words, with the link. The page lists companies among its
  supporters: we link to it and never reproduce their names or logos (rule 2).

## Legal channels and reporting: «Attenzione alle scorciatoie», the bridge to the sister challenge
- Ministry of Health, online sale of non-prescription medicines: online only medicines without a prescription, only
  from authorised pharmacies and parapharmacies, with the common EU logo linked to the Ministry's list.
- D.Lgs. 17/2014: the falsified-medicines directive in Italian law (distance selling, measures against illegal sites).
- AIFA and Transcrime (CAPSULE, 2024): illegal ads recognised «solo il 43% delle volte in Italia».
- AIFA, «Contrasto al crimine farmaceutico»: suspicious online sales are reported with AIFA's form («Segnalazione furti
  di medicinali e casi sospetti», https://www.aifa.gov.it/segnalazione-furti-di-medicinali) to the certified address
  qualita.prodotti@pec.aifa.gov.it; medicrime@aifa.gov.it is for thefts, not online sales. In the app, «Segnala ad
  AIFA» links to the AIFA page.
