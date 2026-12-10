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

## 4. Testi – Lana Horvat
Teste sem shranila v `backend/src/test/java/backend/AuthControllerTest.java`.

**Pozitivna testa:**
1. `registracijaUstvariUporabnikaInNeRazkrijeGesla()` – preverja uspešno registracijo, obrezovanje imena, poenotenje e-pošte in zgoščevanje gesla.
2. `prijavaSPravilnimGeslomUstvariSejo()` – preverja uspešno prijavo in shranjevanje ID-ja uporabnika v sejo.

**Negativna testa:**
3. `registracijaZNeujemajocimaGeslomaVrneNapako()` – preverja, da se račun ne ustvari, če se gesli ne ujemata.
4. `registracijaZObstojecimEmailomVrneKonflikt()` – preverja zavrnitev podvojenega e-poštnega naslova.

Testi uporabljajo anotacije JUnit `@Test`, `@ExtendWith` ter Mockito anotacije `@Mock` in `@InjectMocks`. Nadomestni repozitorij prepreči dostop do prave baze pri testiranju kontrolerjev.

## 5. Skupni rezultat zadnjega izvajanja - 8 testov 

Testi so bili izvedeni iz mape `backend` z ukazom `./mvnw test`. Zadnji rezultat:

[INFO] Tests run: 4, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 10.960 s -- in backend.ReceptControllerTest
[INFO] Tests run: 1, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 1.809 s -- in backend.BackendApplicationTests
[INFO] Running backend.AuthControllerTest
[INFO] Tests run: 4, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 0.284 s -- in backend.AuthControllerTest
[INFO] 
[INFO] Results:
[INFO] 
[INFO] Tests run: 9, Failures: 0, Errors: 0, Skipped: 0
[INFO] 
[INFO] ------------------------------------------------------------------------
[INFO] BUILD SUCCESS
[INFO] ------------------------------------------------------------------------
[INFO] Total time:  14.187 s
[INFO] Finished at: 2026-12-09T19:08:25+01:00
[INFO] ------------------------------------------------------------------------

Na dan zadnjega izvajanja, pred dodajanjem Ivoninih testov, je bilo skupaj 9 testov: osem unit testov kontrolerjev (štirje za recepte in štirje za registracijo oziroma prijavo) ter en test zagona Spring Boot aplikacije.

**Dodatni zagon testa aplikacije:** `BackendApplicationTests` je bil 10. 12. 2026 ponovno zagnan ločeno. Rezultat:

```text
[INFO] Tests run: 1, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 3.081 s -- in backend.BackendApplicationTests
[INFO]
[INFO] Results:
[INFO]
[INFO] Tests run: 1, Failures: 0, Errors: 0, Skipped: 0
[INFO]
[INFO] ------------------------------------------------------------------------
[INFO] BUILD SUCCESS
[INFO] ------------------------------------------------------------------------
[INFO] Total time: 4.798 s
[INFO] Finished at: 2026-12-10T12:41:44+01:00
[INFO] ------------------------------------------------------------------------
```

Izpisana opozorila o dinamičnem nalaganju Java agenta niso preprečila uspešnega izvajanja testa.

## 6. Testi – Ivona Duraković Djordjević

Teste sem shranila v `backend/src/test/java/backend/ProfilControllerTest.java`.

**Pozitivna testa:**
1. `dodajMedPriljubljeneShraniObstojeciRecept()` – preverja, da prijavljen uporabnik lahko doda obstoječi recept med priljubljene in da se povezava shrani.
2. `posodobiProfilNormaliziraImeInEmail()` – preverja uspešno urejanje profila, obrezovanje imena in poenotenje e-poštnega naslova v male črke.

**Negativna testa:**
3. `dodajMedPriljubljeneZavrneNeobstojeciRecept()` – preverja odgovor 404, če uporabnik poskuša dodati recept, ki ne obstaja, ter da se povezava ne shrani.
4. `posodobiProfilZavrneSprememboGeslaObNapacnemTrenutnemGeslu()` – preverja, da napačno trenutno geslo zavrne spremembo in da uporabnikovi podatki niso shranjeni.

## 7. Odgovornost za teste

- Ime: Ivona Duraković Djordjević
- Odgovornost: izdelava testov `dodajMedPriljubljeneShraniObstojeciRecept()`, `dodajMedPriljubljeneZavrneNeobstojeciRecept()`, `posodobiProfilNormaliziraImeInEmail()` in `posodobiProfilZavrneSprememboGeslaObNapacnemTrenutnemGeslu()`.

Testi uporabljajo anotacije JUnit `@Test` in `@ExtendWith` ter Mockito anotaciji `@Mock` in `@InjectMocks`. Repozitoriji in spletna seja so nadomeščeni z mock objekti, zato testi kontrolerjev ne potrebujejo povezave s pravo podatkovno bazo.

## 8. Rezultati in analiza uspešnosti – Ivona

Testi so bili izvedeni iz mape `backend` z ukazom `./mvnw -Dtest=ProfilControllerTest test`. Zadnji rezultat:

```text
[INFO] Running backend.ProfilControllerTest
[INFO] Tests run: 4, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 0.847 s -- in backend.ProfilControllerTest
[INFO]
[INFO] Results:
[INFO]
[INFO] Tests run: 4, Failures: 0, Errors: 0, Skipped: 0
[INFO]
[INFO] ------------------------------------------------------------------------
[INFO] BUILD SUCCESS
[INFO] ------------------------------------------------------------------------
[INFO] Total time:  2.249 s
[INFO] Finished at: 2026-12-10T10:40:13+01:00
[INFO] ------------------------------------------------------------------------
```

Isti ukaz je bil uspešno zagnan dvakrat. Pri obeh zagonih je Mockito izpisal opozorilo o dinamičnem nalaganju Java agenta, vendar opozorilo ni preprečilo izvajanja testov.

Pri prvem zagonu sta dva testa javila Mockito napako `UnnecessaryStubbing`, ker sta vsebovala nepotrebno pripravo metode `getId()`. Pripravi sta bili odstranjeni, nato so vsi štirje testi uspešno prestali ponovni zagon. Napak v preverjanih funkcionalnostih niso odkrili. Zagnan je bil samo razred `ProfilControllerTest`, ne celoten nabor testov projekta.


