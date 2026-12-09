# Poročilo o unit testiranju

## 1. Opis testov

**Pozitivni testi:**
1. `testPridobiVseRecepte()` – preverja uspešno pridobivanje vseh receptov iz podatkovne baze.
2. `testPridobiEnegaObstojeciRecept()` – preverja uspešno pridobivanje posameznega obstoječega recepta.

**Negativni testi:**  
3. `testPridobiEnegaNeobstojeciRecept()` – preverja, ali sistem pravilno vrne status 404, kadar iskani recept ne obstaja.  
4. `testDodajReceptBrezPrijave()` – preverja, ali sistem zavrne dodajanje recepta, kadar uporabnik ni prijavljen.

## 2. Odgovornost za teste

- Ime : Nejc
- Odgovornost: izdelava testov `testPridobiVseRecepte()`,`testPridobiEnegaObstojeciRecept()`,`testPridobiEnegaNeobstojeciRecept()`,`testDodajReceptBrezPrijave()`

## 3. Rezultati in analiza uspešnosti

Testi so izvedeni z ukazom `mvn test` ali `mvn clean test`.

Rezultati testiranja:

[INFO] Tests run: 4, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 0.922 s -- in backend.ReceptControllerTest  
[INFO]  
[INFO] Results:  
[INFO]  
[INFO] Tests run: 4, Failures: 0, Errors: 0, Skipped: 0  
[INFO]  
[INFO] ------------------------------------------------------------------------  
[INFO] BUILD SUCCESS  
[INFO] ------------------------------------------------------------------------  
[INFO] Total time:  17.976 s

Vsi štirje unit testi so bili uspešno izvedeni.
Med končnim testiranjem ni bilo zaznanih napak v preverjanih funkcionalnostih.
Končni rezultat Maven testiranja je bil `BUILD SUCCESS`.


# TEST PUSHANJA SAJ SE VSEBINA NE NALAGA