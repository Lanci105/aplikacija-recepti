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

## GitHub – nalogi

| ID | Naziv naloge | Opis | Odgovorni |
|---|---|---|---|
| TASK-03 | Stikalo merskih enot | Dodati preklopno stikalo »Metrične / Ameriške« ob izbirniku porcij. | Lana Horvat |
| TASK-04 | Pretvarjanje količin | Pretvarjati podprte enote v obe smeri, upoštevati izbrane porcije in ohraniti neprepoznane zapise. | Lana Horvat |

## Povezani GitHub Issue

- [Issue #8: Preklop med enotami](https://github.com/Lanci105/aplikacija-recepti/issues/8)
