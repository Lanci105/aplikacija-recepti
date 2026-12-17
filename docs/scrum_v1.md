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
| E1.1 – Explicit Clarification-Seeking | | |   | 3 |   |
| E1.2 – Quantified / Measurable Requirements | | | 1 | 1 |  1  |
| E1.3 – Bounded Vocabulary & Enumerated Definitions | | | 1 | 1 |  1 |
| E1.4 – Normative & Structural Consistency | | |   | 1 | 2 |
| E1.5 – Explicit Scope & Verification Boundaries | | |   |   | 3 |
| E2.1 – Atomic Functional & Behavioral Statements | | |   | 2 |  1 |
| E2.2 – Singular Architecture & Design Facts | | |   | 1  | 2 |
| E2.3 – Isolated Risk, Assumption, Edge-Case & Constraint Entries | | |  1 | 2 |   |
| E2.4 – Singular Definitional, Scenario & Relational Statements | | |   | 1 |  2 |
| E2.5 – Singular Security & Privacy Properties | | | 2 | 1  |   |
| E3.1 – Verification Criteria & Measurable Outcomes | | |   |   | 3 |
| E3.2 – Verification Scenarios & Validation Methods | | |  1 | 2 |   |
| E3.3 – Comprehensive Verification Coverage | | |  1 | 1 | 1 |
| E3.4 – Verification Completion & Readiness | | |   |   | 3 |

### 3.2 Precise (P) – natančnost specifikacije

| Kriterij | 1 | 2 | 3 | 4 | 5 |
|---|---:|---:|--:|--:|--:|
| P1.1 – Declared Assumptions & Dependencies | | | 1 | 1  | 1  |
| P1.2 – Explicit Constraint & Scope Boundaries | | |   | 1 | 2 |
| P1.3 – Requirement/Task-Level Dependency & Risk Traceability | | |   |  2 | 1 |
| P1.4 – Dependency Verification & Failure-Mode Handling | | |   | 2 | 1 |
| P2.1 – Functional and User Requirement Coverage | | |   | 1 | 2 |
| P2.2 – Exceptional Behavior & Scope Definition | | |  1 | 2 |   |
| P2.3 – Technical, Operational & Quality Constraints | | | 1 | 2 |   |
| P2.4 – Dependency & Delivery Planning | | |   | 3 |   |
| P2.5 – Specification Completeness Management | | |   | 2 |  1 |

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

**Ocena časa:** 30 minut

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

**Ocena časa:** 60 minut

**Ocena zahtevnosti:** 3

**Povezava do issue:** https://github.com/Lanci105/aplikacija-recepti/issues/16
