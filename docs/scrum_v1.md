# Scrum v1 – Predlaganje receptov na podlagi sestavin

## 1. Opis uporabniške zgodbe

**Uporabniška zgodba:**

Kot uporabnik želim, da aplikacija na podlagi sestavin, ki jih imam trenutno doma, predlaga recepte, ki jih lahko pripravim, da zmanjšam količino zavržene hrane in nepotrebne nakupe.

**Opis funkcionalnosti:**

Uporabnik bo lahko v aplikaciji vnesel sestavine, ki jih ima trenutno doma. Aplikacija bo vnesene sestavine primerjala s sestavinami obstoječih receptov v podatkovni bazi in prikazala recepte, ki jih uporabnik lahko pripravi.

## 2. Sprejemni kriteriji

1. Uporabnik lahko vnese več sestavin.
2. Uporabnik lahko dodaja in odstranjuje sestavine s seznama.
3. Aplikacija primerja vnesene sestavine s sestavinami receptov.
4. Aplikacija prikaže recepte, za katere ima uporabnik vse potrebne sestavine.
5. Če ni ustreznih receptov, aplikacija pokaže obvestilo.
6. Če uporabnik ne vnese nobene sestavine, ga aplikacija pozove k vnosu.

## 3. Ocena kakovosti specifikacije po modelu EPIC

- 1 – sploh se ne strinjam,  
- 2 – ne strinjam se,  
- 3 – niti se strinjam niti se ne strinjam,  
- 4 – strinjam se,  
- 5 – popolnoma se strinjam.

### 3.1 Expressive (E) – jasnost specifikacije

| Kriterij | 1 | 2 | 3 | 4 | 5 |
|---|---:|---:|--:|--:|--:|
| E1.1 – Explicit Clarification-Seeking | | |   | 2 |   |
| E1.2 – Quantified / Measurable Requirements | | | 1 |   |  1  |
| E1.3 – Bounded Vocabulary & Enumerated Definitions | | |   | 1 |  1 |
| E1.4 – Normative & Structural Consistency | | |   |   | 2 |
| E1.5 – Explicit Scope & Verification Boundaries | | |   |   | 2 |
| E2.1 – Atomic Functional & Behavioral Statements | | |   | 1 |  1 |
| E2.2 – Singular Architecture & Design Facts | | |   | 1  | 1 |
| E2.3 – Isolated Risk, Assumption, Edge-Case & Constraint Entries | | |  1 | 1 |   |
| E2.4 – Singular Definitional, Scenario & Relational Statements | | |   | 1 |  1 |
| E2.5 – Singular Security & Privacy Properties | | | 2 |   |   |
| E3.1 – Verification Criteria & Measurable Outcomes | | |   |   | 2 |
| E3.2 – Verification Scenarios & Validation Methods | | |  1 | 1 |   |
| E3.3 – Comprehensive Verification Coverage | | |  1 | 1 |   |
| E3.4 – Verification Completion & Readiness | | |   |   | 2 |

### 3.2 Precise (P) – natančnost specifikacije

| Kriterij | 1 | 2 | 3 | 4 | 5 |
|---|---:|---:|--:|--:|--:|
| P1.1 – Declared Assumptions & Dependencies | | | 1 |   | 1  |
| P1.2 – Explicit Constraint & Scope Boundaries | | |   | 1 | 1  |
| P1.3 – Requirement/Task-Level Dependency & Risk Traceability | | |   |  1 | 1 |
| P1.4 – Dependency Verification & Failure-Mode Handling | | |   | 2 |   |
| P2.1 – Functional and User Requirement Coverage | | |   |   | 2 |
| P2.2 – Exceptional Behavior & Scope Definition | | |  1 | 1 |   |
| P2.3 – Technical, Operational & Quality Constraints | | | 1 | 1  |   |
| P2.4 – Dependency & Delivery Planning | | |   | 2 |   |
| P2.5 – Specification Completeness Management | | |   | 2 |   |

## 4. ISSUES

### Issue 1 – Dodaj vnos sestavin, ki jih ima uporabnik doma

**Naziv issue:** Dodaj vnos sestavin, ki jih ima uporabnik doma  
**Opis:**  Uporabniku omogočimo vnos sestavin, ki jih ima trenutno doma.  
**Implementacija:**  V Reactu pripravim vnosno polje, v katero uporabnik vpiše sestavino, ki jo ima doma. Dodam gumb »Dodaj«, s katerim uporabnik potrdi vnos.  
**Odgovoren član:**  Lana Horvat  
**Ocena (Minute):**  60  
**Ocena zahtevnosti:**  3  
**Povezava do issue:** https://github.com/Lanci105/aplikacija-recepti/issues/11


### Issue 2 – Omogoči dodajanje in odstranjevanje sestavin

**Naziv issue:** Omogoči dodajanje in odstranjevanje sestavin  
**Opis:**  Uporabnik lahko dodaja sestavine na seznam in odstrani tiste, ki jih ne želi več uporabiti.  
**Implementacija:**  V Reactu ustvarim seznam vnesenih sestavin. Uporabnik lahko dodaja nove sestavine in odstrani posamezno sestavino z gumbom za odstranitev oz z x. Seznam se ob vsaki spremembi posodobi.  
**Odgovoren član:**  Lana Horvat  
**Ocena (Minute):**  30  
**Ocena zahtevnosti:**  2  
**Povezava do issue:** https://github.com/Lanci105/aplikacija-recepti/issues/12


### Issue 3 – Implementacija primerjave sestavin

**Naziv issue:** Implementacija primerjave sestavin  
**Opis:**  Aplikacija primerja sestavine, ki jih ima uporabnik doma, s sestavinami posameznega recepta.  
**Implementacija:** Pripravimo funkcijo, ki primerja uporabnikove sestavine s sestavinami shranjenih receptov. Pri primerjavi ne upoštevamo velikih in malih črk ter količin in merskih enot. Recept je ustrezen, če ima uporabnik vse njegove potrebne sestavine.  
**Odgovoren član:**  Nejc Urisek  
**Ocena (Minute):**  60  
**Ocena zahtevnosti:**  3  
**Povezava do issue:** https://github.com/Lanci105/aplikacija-recepti/issues/13


### Issue 4 – Prikaz receptov, ki jih uporabnik lahko pripravi

**Naziv issue:** Prikaz receptov, ki jih uporabnik lahko pripravi

**Opis:** Aplikacija prikaže recepte, za katere ima uporabnik vse potrebne sestavine.

**Implementacija:** V `SestavineDoma.jsx` s funkcijo `poisciRecepte` poiščemo recepte, ki ustrezajo uporabnikovim sestavinam, in rezultat posredujemo komponenti `PredlogiReceptov.jsx`. Ta prikaže ustrezne recepte kot kartice; klik na kartico pokliče `odpriRecept` in odpre podrobnosti recepta. Med nalaganjem in ob napaki se prikaže ustrezno obvestilo.

**Odgovoren član:** Ivona Duraković Djordjević

**Ocena (Story Points):** 2 SP (predlog za planning poker)

**Ocena časa:** 30 minut (ocena)

**Ocena zahtevnosti:** 2

**Povezava do issue:** https://github.com/Lanci105/aplikacija-recepti/issues/14


### Issue 5 – Dodajanje obvestila, kadar ni ustreznih receptov

**Naziv issue:** Dodajanje obvestila, kadar ni ustreznih receptov  
**Opis:**  Če aplikacija ne najde receptov, za katere ima uporabnik vse sestavine mu prikaže obvestilo.  
**Implementacija:** Preverimo, ali seznam ustreznih receptov vsebuje rezultate. Če ne vsebuje nobenega, prikažemo sporočilo »Ni ustreznih receptov.« Če uporabnik ni vnesel nobene sestavine, prikažemo sporočilo »Vnesite vsaj eno sestavino.«  
**Odgovoren član:**  Nejc Urisek  
**Ocena (Minute):**  20  
**Ocena zahtevnosti:**  2  
**Povezava do issue:** https://github.com/Lanci105/aplikacija-recepti/issues/15


### Issue 6 – Testiranje funkcionalnosti predlaganja receptov

**Naziv issue:** Testiranje funkcionalnosti predlaganja receptov

**Opis:** Preverimo delovanje vnosa sestavin, primerjave in prikaza ustreznih receptov.

**Implementacija:** V brskalniku preverimo dodajanje več sestavin; prikaz recepta, ko so vnesene vse njegove sestavine; odsotnost recepta, ko ena sestavina manjka; odstranitev sestavine; sporočilo pri praznem seznamu in pri neujemajočih se sestavinah; ter odpiranje podrobnosti s klikom na kartico. Preverimo tudi, da primerjava prezre velike/male črke, količine in merske enote.

**Rezultat preverjanja:** Uspešno. V brskalniku sta bili vneseni sestavini `200 ML MLEKO` in `200 G sladkor`; prikazal se je recept »browniji«. Po odstranitvi sladkorja se je prikazalo sporočilo, da ni ustreznih receptov; po odstranitvi še zadnje sestavine se je prikazal poziv za vnos sestavin. Klik na kartico je odprl podrobnosti recepta.

**Odgovoren član:** Ivona Duraković Djordjević

**Ocena (Story Points):** 3 SP (predlog za planning poker)

**Ocena časa:** 60 minut (ocena)

**Ocena zahtevnosti:** 3

**Povezava do issue:** https://github.com/Lanci105/aplikacija-recepti/issues/16

---

# Ivonin del – US-03: Priljubljeni recepti

## Uporabniška zgodba

Kot prijavljena uporabnica želim recepte dodajati med priljubljene in jih odstraniti iz seznama, da lahko hitro najdem recepte, ki jih želim pripraviti.

## Sprejemni kriteriji

1. Prijavljena uporabnica lahko na kartici ali v podrobnostih recept shrani med priljubljene; gumb pokaže posodobljeno stanje, recept pa je viden v zavihku »Priljubljeni« profila.
2. Uporabnica lahko recept odstrani iz seznama; recept ostane v skupni zbirki.
3. Brez veljavne seje API zavrne ogled in spremembo s HTTP 401, vmesnik pa ponudi prijavo oziroma prikaže napako.
4. Ponovljena zahteva za isti recept ne ustvari dvojnika.
5. Shranjevanje neobstoječega recepta vrne HTTP 404.

## Ročna ocena po modelu EPIC

Spodnje ocene so predlog za ročno presojo Ivone po lestvici 1–5 (1 = sploh se ne strinjam, 5 = popolnoma se strinjam); Ivona jih mora pred oddajo osebno pregledati in po potrebi popraviti.

### Expressive (E) – jasnost in nedvoumnost

| Kriterij | Ocena | Utemeljitev |
|---|---:|---|
| E1.1 Explicit Clarification-Seeking | 3 | Glavni tokovi so jasni, vendar niso opredeljeni vsi robni primeri poteka seje. |
| E1.2 Quantified / Measurable Requirements | 4 | Kriteriji določajo preverljive rezultate in odziva HTTP 401/404. |
| E1.3 Bounded Vocabulary & Enumerated Definitions | 4 | Izrazi priljubljeni recept, seja in odstranitev so uporabljeni dosledno. |
| E1.4 Normative & Structural Consistency | 5 | Zgodba, kriteriji in opis implementacije so skladni. |
| E1.5 Explicit Scope & Verification Boundaries | 5 | Jasno je, da odstranitev iz priljubljenih ne izbriše recepta iz zbirke. |
| E2.1 Atomic Functional & Behavioral Statements | 4 | Kriteriji so večinoma ločeni po vedenju; prvi združuje prikaz gumba in profila. |
| E2.2 Singular Architecture & Design Facts | 4 | API, seja in povezovalna entiteta so določeni brez nasprotujočih predpostavk. |
| E2.3 Isolated Risk, Assumption, Edge-Case & Constraint Entries | 4 | Neprijavljena seja, dvojnik in neobstoječ recept so navedeni posebej. |
| E2.4 Singular Definitional, Scenario & Relational Statements | 4 | Scenariji so razdeljeni po dejanjih, z nekaj povezanimi rezultati v prvem. |
| E2.5 Singular Security & Privacy Properties | 4 | Identiteta se pridobi iz seje; politika hrambe podatkov ni podrobneje opisana. |
| E3.1 Verification Criteria & Measurable Outcomes | 5 | Prikaz, shranitev povezave in statusne kode so preverljivi. |
| E3.2 Verification Scenarios & Validation Methods | 4 | Zajeti so uspešni in neuspešni scenariji, konkretni koraki preverjanja pa niso del kriterijev. |
| E3.3 Comprehensive Verification Coverage | 4 | Pokriti so glavni tokovi in napake; napaka omrežja ni specificirana. |
| E3.4 Verification Completion & Readiness | 4 | Zgodba je pripravljena za izvedbo in preverjanje, razen nedoločenega vedenja ob napaki omrežja. |

### Precise (P) – natančnost in popolnost

| Kriterij | Ocena | Utemeljitev |
|---|---:|---|
| P1.1 Declared Assumptions & Dependencies | 4 | Predpostavljeni so delujoča prijava, seja in obstoječi recepti. |
| P1.2 Explicit Constraint & Scope Boundaries | 5 | Funkcija velja za prijavljene uporabnike; recept se ob odstranitvi ohrani. |
| P1.3 Requirement/Task-Level Dependency & Risk Traceability | 4 | Vedenja sledijo povezavi uporabnik–recept, povezava nalog s kriteriji na GitHubu pa je še potrebna. |
| P1.4 Dependency Verification & Failure-Mode Handling | 4 | Seja in neobstoječ recept imata določena odziva; napaka baze ni opredeljena. |
| P2.1 Functional and User Requirement Coverage | 5 | Dodajanje, pregled in odstranjevanje pokrivajo uporabniško potrebo. |
| P2.2 Exceptional Behavior & Scope Definition | 4 | Določeni so neprijavljena seja, dvojnik in napačen ID; drugih napak ni. |
| P2.3 Technical, Operational & Quality Constraints | 4 | API in enoličnost sta določena, meril zmogljivosti pa ni. |
| P2.4 Dependency & Delivery Planning | 3 | Naloge in ocene so razdeljene spodaj, rok izvedbe ni določen. |
| P2.5 Specification Completeness Management | 4 | Zgodba vsebuje kriterije in izvedbeni opis; odprto ostaja ravnanje ob izpadu povezave. |

## Naloge in planning poker

Glavni GitHub issue za zgodbo: [Issue #9 – Pregled priljubljenih](https://github.com/Lanci105/aplikacija-recepti/issues/9). Podnaloge so povezane z njim kot pod-issueji.

Ocena je izražena v story points po Fibonacci lestvici. To so moje ocene za planning poker; skupinsko glasovanje in stanje nalog je treba evidentirati na GitHub tabli.

| Naloga | Merljiv rezultat | Odgovorna | Ocena | GitHub Issue |
|---|---|---|---:|---|
| Prikaz gumba in stanja priljubljenosti | Kartice in podrobnosti prikažejo pravilno stanje ter dostopno ime gumba. | Ivona Duraković Djordjević | 2 SP | [Issue #17](https://github.com/Lanci105/aplikacija-recepti/issues/17) |
| API za shranjevanje in odstranjevanje | Seja določi uporabnika; dodajanje, odstranitev in seznam delujejo brez dvojnikov. | Ivona Duraković Djordjević | 3 SP | [Issue #18](https://github.com/Lanci105/aplikacija-recepti/issues/18) |
| Prikaz priljubljenih v profilu | Profil pokaže seznam, prazno stanje in možnost odstranitve. | Ivona Duraković Djordjević | 3 SP | [Issue #19](https://github.com/Lanci105/aplikacija-recepti/issues/19) |
| Preverjanje sprejemnih kriterijev | Preverjeni so uspešni tokovi, odstranitev ter odziva 401 in 404. | Ivona Duraković Djordjević | 3 SP | [Issue #20](https://github.com/Lanci105/aplikacija-recepti/issues/20) |

## Podrobnosti implementacije

- Backend uporablja povezovalno entiteto `PriljubljenRecept`; kombinacija uporabnika in recepta je enolična.
- `ProfilController` ponuja `GET /api/profil/priljubljeni`, `POST /api/profil/priljubljeni/{receptId}` in `DELETE /api/profil/priljubljeni/{receptId}`. Identiteta se pridobi iz seje.
- React nalaga priljubljene prijavljene uporabnice, prikazuje stanje na karticah in v podrobnostih ter omogoča ogled in odstranitev iz profila.
- Naloge so dodeljene Ivoni Duraković Djordjević in so v GitHubu trenutno v stanju Todo. Projektna tabla »Aplikacija recepti - scrum« že obstaja, vendar issuejev zaradi omejenega dostopa ni bilo mogoče povezati neposredno s tablo. Story points so predlagane ocene zahtevnosti; skupina naj jih potrdi s planning pokerjem in nato posodobi na GitHubu.
