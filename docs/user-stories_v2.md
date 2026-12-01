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