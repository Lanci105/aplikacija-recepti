# US-01: Preračun števila porcij

**ID:** US-01  
**Odgovorni član:** Nejc  
**Ocenjena zahtevnost naloge:** 3/5

## Uporabniška zgodba

Kot uporabnik želim spreminjati število porcij pri izbranem receptu, da se količine sestavin samodejno prilagodijo številu oseb, za katere pripravljam jed.

## Sprejemni kriteriji (Acceptance Criteria)

### 1. Prikaz začetnega števila porcij

- **Given:** Uporabnik odpre podrobnosti izbranega recepta.
- **When:** Sistem prikaže podrobnosti recepta.
- **Then:** Sistem prikaže prvotno število porcij recepta.

### 2. Povečanje števila porcij

- **Given:** Uporabnik ima odprte podrobnosti recepta.
- **When:** Klikne gumb »+«.
- **Then:** Sistem poveča število porcij za ena in ustrezno preračuna količine sestavin.

### 3. Zmanjšanje števila porcij

- **Given:** Uporabnik ima izbrano več kot eno porcijo.
- **When:** Klikne gumb »−«.
- **Then:** Sistem zmanjša število porcij za ena in ustrezno preračuna količine sestavin.

### 4. Preprečevanje neveljavnega števila porcij

- **Given:** Uporabnik ima izbrano eno porcijo.
- **When:** Poskuša zmanjšati število porcij.
- **Then:** Sistem onemogoči gumb »−« in število porcij ostane ena.

### 5. Omejitev največjega števila porcij

- **Given:** Uporabnik ima izbranih 99 porcij.
- **When:** Poskuša povečati število porcij.
- **Then:** Sistem onemogoči gumb »+« in število porcij ostane 99.

### 6. Sestavine brez številčne količine

- **Given:** Recept vsebuje sestavino brez številčne količine.
- **When:** Uporabnik spremeni število porcij.
- **Then:** Sistem sestavino prikaže nespremenjeno.

## Podrobnosti implementacije

- Ob odprtju recepta se nastavi prvotno število porcij.
- Preračuna količine sestavin glede na izbrano število porcij.
- V podrobnem prikazu recepta sta dodana gumba »+« in »−« za spreminjanje števila porcij.
- Število porcij je omejeno na najmanj 1 in največ 99.
- Količine sestavin se samodejno posodabljajo ob spremembi števila porcij.
- Sestavine brez številčne količine ostanejo nespremenjene.
- Originalni podatki recepta se ne spreminjajo, saj se preračunavanje izvaja samo na frontend strani.

## GitHub – nalogi

| ID      | Naziv naloge | Opis | Odgovorni |
|---------|---|---|---|
| TASK-01 | Izdelava kontrol za spreminjanje porcij | Dodajanje gumbov za povečanje in zmanjšanje števila porcij v podrobnem prikazu recepta. | Nejc |
| TASK-02 | Implementacija preračunavanja sestavin | Samodejno preračunavanje količin sestavin glede na izbrano število porcij in preverjanje dovoljenih vrednosti. | Nejc |

### Povezani GitHub Issue

- [Issue #7: Preračun števila porcij](https://github.com/Lanci105/aplikacija-recepti/issues/7)

---
# US-02: Pretvorba ameriških in metričnih enot

**ID:** US-02

**Odgovorni član:** Lana Horvat
**Ocenjena zahtevnost naloge:** 3/5 (srednja)

## Uporabniška zgodba

Kot uporabnica, ki si ogleduje recept, želim preklopiti med metričnimi in ameriškimi merskimi enotami, da lahko količine sestavin preberem v enotah, ki jih poznam.

## Sprejemni kriteriji

### 1. Prikaz metričnih enot ob odprtju

- **Given:** Uporabnica odpre podrobnosti recepta, ki vsebuje sestavine v gramih in mililitrih.
- **When:** Se prikaže seznam sestavin.
- **Then:** Stikalo je nastavljeno na »Metrične«, količine pa so prikazane v metričnih enotah.

### 2. Pretvorba v ameriške enote

- **Given:** Recept vsebuje sestavino »200 g moke« in sestavino »300 ml mleka«.
- **When:** Uporabnica preklopi stikalo na »Ameriške«.
- **Then:** Prikaz se spremeni približno v »7,05 oz moke« in »1,27 skodelice mleka«.

### 3. Pretvorba nazaj v metrične enote

- **Given:** Uporabnica gleda sestavine v ameriških enotah.
- **When:** Preklopi stikalo nazaj na »Metrične«.
- **Then:** Sistem ponovno prikaže metrične količine, na primer »1 skodelica« kot približno »236,59 ml« in »1 oz« kot približno »28,35 g«.

### 4. Usklajevanje s številom porcij

- **Given:** Recept za 2 porciji vsebuje »200 g moke«.
- **When:** Uporabnica izbere 4 porcije in ameriške enote.
- **Then:** Sistem prikaže približno »14,11 oz moke«.

### 5. Neprepoznana sestavina ali enota

- **Given:** Sestavina nima številčne količine ali vsebuje enoto, ki je sistem ne prepozna.
- **When:** Uporabnica preklopi merske enote.
- **Then:** Ta sestavina ostane prikazana kot prej, ostale prepoznane sestavine pa se pretvorijo brez napake.

### 6. Nespremenjeni shranjeni recept

- **Given:** Uporabnica je preklopila prikaz enot.
- **When:** Zapre recept in ga ponovno odpre.
- **Then:** Recept v podatkovni bazi ostane nespremenjen, prikaz pa se začne v metričnih enotah.

## Podrobnosti implementacije

- Stikalo »Metrične / Ameriške« je ob izbirniku števila porcij v podrobnostih recepta.
- Frontend pretvarja prepoznane količine samo za prikaz; izvirni zapis sestavin v podatkovni bazi se ne spreminja.
- Pretvorba je povezana s preračunom porcij, zato najprej upošteva izbrano število porcij in nato prikaže količino v izbranem sistemu.
- Metrične enote vključujejo g, kg, ml in l; ameriške vključujejo oz, lb, skodelice, jedilne žlice in čajne žličke.
- Če količina ali merska enota ni prepoznana, se sestavina prikaže nespremenjena.
- Stikalo je dostopno tudi s tipkovnico in sporoča svoje stanje bralnikom zaslona.

## Povezani GitHub Issue

- [Issue #8: Preklop med enotami](https://github.com/Lanci105/aplikacija-recepti/issues/8)

---

# US-03: Shranjevanje in pregled priljubljenih receptov

**ID:** US-03
**Odgovorni član:** Ivona Duraković Djordjević
**Ocenjena zahtevnost naloge:** 3/5 (srednja)

## Uporabniška zgodba

Kot prijavljena uporabnica želim recepte dodajati med priljubljene in jih odstraniti iz seznama, da lahko hitro najdem recepte, ki jih želim pripraviti.

## Sprejemni kriteriji

### 1. Dodajanje recepta med priljubljene

- **Given:** Uporabnica je prijavljena in recept še ni med njenimi priljubljenimi.
- **When:** Pri receptu izbere »Shrani med priljubljene«.
- **Then:** Recept se shrani za njen račun, prikaz gumba se posodobi in recept je viden v zavihku »Priljubljeni« profila.

### 2. Odstranjevanje recepta

- **Given:** Recept je med priljubljenimi prijavljene uporabnice.
- **When:** Izbere »Odstrani iz priljubljenih«.
- **Then:** Recept se odstrani iz njenega seznama, ne izbriše pa se iz skupne zbirke receptov.

### 3. Poskus brez prijave

- **Given:** Obiskovalka ni prijavljena.
- **When:** Poskuša dodati recept med priljubljene ali odpreti seznam priljubljenih.
- **Then:** Strežnik vrne HTTP 401, aplikacija pa uporabnici prikaže poziv k prijavi oziroma napako nalaganja; priljubljeni recepti se ne spremenijo.

### 4. Neveljaven oziroma že shranjen recept

- **Given:** Uporabnica je prijavljena.
- **When:** Dvakrat pošlje zahtevo za shranjevanje istega recepta ali poda ID neobstoječega recepta.
- **Then:** Podvojena povezava se ne ustvari; za neobstoječi recept API vrne HTTP 404.

## Podrobnosti implementacije

- Povezovalna entiteta `PriljubljenRecept` poveže uporabnika in recept; kombinacija uporabnika in recepta je enolična.
- `ProfilController` ponuja pridobitev seznama ter dodajanje in odstranjevanje (`GET /api/profil/priljubljeni`, `POST` in `DELETE /api/profil/priljubljeni/{receptId}`).
- Identiteta uporabnice se pridobi iz seje na strežniku; endpointi ne sprejemajo ID-ja uporabnika od odjemalca.
- React prikaže stanje priljubljenosti na karticah in v podrobnostih ter omogoča ogled in odstranjevanje v profilu.

## Povezani GitHub Issue

- Za ustvariti v repozitoriju `Lanci105/aplikacija-recepti` (naslov: **Shranjevanje in pregled priljubljenih receptov**).

---

# US-04: Urejanje uporabniškega profila

**ID:** US-04
**Odgovorni član:** Ivona Duraković Djordjević
**Ocenjena zahtevnost naloge:** 3/5 (srednja)

## Uporabniška zgodba

Kot prijavljena uporabnica želim spremeniti prikazno uporabniško ime in e-poštni naslov ter po želji geslo, da so podatki mojega računa posodobljeni.

## Sprejemni kriteriji

### 1. Uspešna sprememba podatkov

- **Given:** Uporabnica je prijavljena in vnese veljavno uporabniško ime ter veljaven e-poštni naslov.
- **When:** Shrani spremembe profila.
- **Then:** API shrani podatke, vrne posodobljene javne podatke uporabnice, vmesnik pa prikaže novo ime in e-poštni naslov.

### 2. Neveljavno uporabniško ime ali e-pošta

- **Given:** Uporabnica je prijavljena.
- **When:** Pusti ime ali e-pošto prazno oziroma vnese neveljaven e-poštni naslov.
- **Then:** Spremembe se ne shranijo in vmesnik prikaže razumljivo napako.

### 3. E-poštni naslov je že zaseden

- **Given:** Vnese e-poštni naslov, ki pripada drugemu računu.
- **When:** Shrani profil.
- **Then:** Strežnik zavrne spremembo in uporabnica prejme napako; obstoječi podatki ostanejo nespremenjeni.

### 4. Sprememba gesla

- **Given:** Uporabnica želi spremeniti geslo.
- **When:** Vnese pravilno trenutno geslo in novo geslo z vsaj 8 znaki.
- **Then:** Strežnik shrani novo zgoščeno geslo.
- **And:** Če je trenutno geslo napačno ali je novo geslo prekratko, strežnik spremembo zavrne in staro geslo ostane veljavno.

### 5. Poskus brez prijave

- **Given:** Zahteva nima veljavne uporabniške seje.
- **When:** Pošlje zahtevo za spremembo profila.
- **Then:** API vrne HTTP 401 in podatki računa se ne spremenijo.

## Podrobnosti implementacije

- Modal `ProfileModal` omogoča spremembo imena, e-pošte in neobvezno spremembo gesla.
- `PUT /api/auth/jaz` posodobi profil trenutne seje; strežnik validira obvezna polja, obliko e-pošte in dolžino gesla.
- E-poštni naslov se normalizira in mora ostati enoličen. Geslo se shrani kot BCrypt zgoščena vrednost.
- Ob uspehu frontend posodobi podatke prijavljene uporabnice; ob napaki prikaže sporočilo API-ja.

## Povezani GitHub Issue

- Za ustvariti v repozitoriju `Lanci105/aplikacija-recepti` (naslov: **Urejanje uporabniškega profila**).

---

# US-05: Brisanje uporabniškega profila

**ID:** US-05
**Odgovorni član:** Ivona Duraković Djordjević
**Ocenjena zahtevnost naloge:** 4/5 (zahtevna)

## Uporabniška zgodba

Kot prijavljena uporabnica želim trajno izbrisati svoj profil, da lahko odstranim svoj račun in z njim povezane osebne vsebine.

## Sprejemni kriteriji

### 1. Potrjeno brisanje računa

- **Given:** Uporabnica je prijavljena in izbere »Izbriši profil«.
- **When:** Potrdi opozorilo o trajnem brisanju.
- **Then:** Račun se izbriše skupaj z njenimi recepti in povezavami do priljubljenih receptov; seja se zaključi, uporabnica pa se vrne v neprijavljeni pogled.

### 2. Preklic brisanja

- **Given:** Uporabnica izbere »Izbriši profil«.
- **When:** V potrditvenem oknu izbere preklic.
- **Then:** Račun in z njim povezani podatki ostanejo nespremenjeni.

### 3. Brisanje brez prijave

- **Given:** Zahteva nima veljavne uporabniške seje.
- **When:** Pokliče endpoint za brisanje profila.
- **Then:** API vrne HTTP 401 in noben račun ali vsebina se ne izbriše.

### 4. Napaka med brisanjem

- **Given:** Brisanje povezane vsebine ali računa ne uspe.
- **When:** Strežnik obdela zahtevo za brisanje.
- **Then:** Transakcija se razveljavi, uporabnica prejme napako, ne ostane pa delno izbrisan račun.

## Podrobnosti implementacije

- `DELETE /api/profil/racun` je dostopen samo uporabnici z veljavno sejo.
- Backend v transakciji izbriše njene priljubljene povezave, priljubljene povezave na njenih receptih, njene recepte in nazadnje račun.
- Po uspešnem brisanju se seja invalidira. Napaka med transakcijo prepreči delno brisanje.
- `ProfileModal` pred klicem endpointa zahteva izrecno potrditev in po uspehu frontend odjavi uporabnico ter zapre profil.

## Povezani GitHub Issue

- Za ustvariti v repozitoriju `Lanci105/aplikacija-recepti` (naslov: **Brisanje uporabniškega profila**).

---

# US-06: Dodajanje in brisanje komentarja

**ID:** US-06
**Odgovorni član:** Ivona Duraković Djordjević
**Ocenjena zahtevnost naloge:** 3/5 (srednja)

## Uporabniška zgodba

Kot prijavljena uporabnica želim dodati komentar k receptu in po potrebi izbrisati svoj komentar, da lahko delim svoje izkušnje in popravim lastno objavo.

## Sprejemni kriteriji

### 1. Uspešna objava komentarja

- **Given:** Uporabnica je prijavljena in si ogleduje recept.
- **When:** Vnese komentar z besedilom in izbere »Objavi komentar«.
- **Then:** Sistem komentar shrani ter ga prikaže pri receptu z imenom avtorice in datumom objave.

### 2. Prazno ali predolgo besedilo

- **Given:** Uporabnica je odprla obrazec za komentar.
- **When:** Odda prazen komentar ali besedilo, daljše od 1500 znakov.
- **Then:** Sistem komentarja ne shrani in prikaže ustrezno napako.

### 3. Uspešen izbris lastnega komentarja

- **Given:** Prijavljena uporabnica je avtorica prikazanega komentarja.
- **When:** Izbere »Izbriši komentar« in potrdi izbris.
- **Then:** Sistem komentar izbriše in ga odstrani s seznama pri receptu.

### 4. Poskus izbrisa tujega komentarja

- **Given:** Prijavljena uporabnica ni avtorica komentarja.
- **When:** Poskusi izbrisati ta komentar.
- **Then:** Sistem izbrisa ne dovoli in komentar ostane prikazan.

## Podrobnosti implementacije

- Entiteta `Komentar` vsebuje besedilo, oceno, avtorja, recept in čas objave.
- API omogoča branje komentarjev, njihovo dodajanje za prijavljenega uporabnika in brisanje samo lastnega komentarja.
- Obrazec in seznam komentarjev sta na strani podrobnosti recepta.
- Pri brisanju recepta ali uporabniškega profila se odstranijo tudi pripadajoči komentarji.

## Povezani GitHub Issue

- [Issue #5: Dodajanje in brisanje komentarja](https://github.com/Lanci105/aplikacija-recepti/issues/5)

---

# US-07: Ocenjevanje recepta

**ID:** US-07
**Odgovorni član:** Ivona Duraković Djordjević
**Ocenjena zahtevnost naloge:** 2/5 (lahka)

## Uporabniška zgodba

Kot prijavljena uporabnica želim oceniti recept z lestvico od 1 do 5 zvezdic, da lahko izrazim svoje mnenje in pomagam drugim pri izbiri jedi.

## Sprejemni kriteriji

### 1. Uspešna ocena

- **Given:** Uporabnica je prijavljena in si ogleduje recept.
- **When:** Izbere oceno od 1 do 5 zvezdic in objavi komentar.
- **Then:** Sistem shrani oceno skupaj s komentarjem in jo prikaže ob komentarju.

### 2. Neveljavna ocena

- **Given:** Uporabnica oddaja oceno recepta.
- **When:** Vnese oceno, nižjo od 1 ali višjo od 5.
- **Then:** Sistem zavrne vnos in ocene ne shrani.

### 3. Prikaz povprečne ocene

- **Given:** Recept ima vsaj eno oceno.
- **When:** Uporabnica odpre podrobnosti recepta.
- **Then:** Sistem prikaže povprečje ocen in število ocen.

### 4. Ocenjevanje brez prijave

- **Given:** Obiskovalka ni prijavljena.
- **When:** Poskusi oddati oceno.
- **Then:** Sistem ji ponudi prijavo in ocene ne shrani.

## Podrobnosti implementacije

- Ocena je celo število od 1 do 5 in je shranjena skupaj s komentarjem.
- Backend zavrne oceno zunaj dovoljenega razpona.
- Frontend prikaže zvezdice pri komentarju ter povprečno oceno in število ocen pri receptu.

## Povezani GitHub Issue

- [Issue #6: Ocenjevanje recepta](https://github.com/Lanci105/aplikacija-recepti/issues/6)
