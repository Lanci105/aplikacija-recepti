import { useState } from "react";
import "./SestavineDoma.css";

// Obrazec za vnos in urejanje seznama sestavin, ki jih ima uporabnik doma.
// Pogoste oblike besed poenotimo za primerjavo sestavin.
const oblike = {
  moke: "moka", moko: "moka", mleka: "mleko", mleku: "mleko",
  jajca: "jajce", jajci: "jajce", jajc: "jajce", jajce: "jajce",
  sladkorja: "sladkor", soli: "sol", olja: "olje", masla: "maslo",
  cebule: "cebula", cebulo: "cebula", paradiznika: "paradiznik",
  paradizniki: "paradiznik", cesna: "cesen",
};

function imeSestavine(besedilo, prepoznajEnoto) {
  let ime = String(besedilo || "").trim();
  // Odstranimo začetno količino in prepoznano mersko enoto.
  const kolicina = ime.match(/^\d+(?:[.,/]\d+)?\s*/);
  if (kolicina) {
    ime = ime.slice(kolicina[0].length);
    const enota = prepoznajEnoto(ime);
    if (enota) ime = ime.slice(enota.dolzina).trim();
  }
  ime = ime.toLocaleLowerCase("sl").normalize("NFD").replace(/[\u0300-\u036f]/g, "").replace(/\s+/g, " ").trim();
  return oblike[ime] || ime;
}

function SestavineDoma({ seznam, setSeznam, recepti, odpriRecept, razdeliSestavine, prepoznajEnoto, nalaganje, napaka }) {
  const [vnos, setVnos] = useState("");
  const [sporocilo, setSporocilo] = useState("");

  // Odstranimo odvečne presledke in preprečimo prazne ali podvojene vnose.
  function dodajSestavino(event) {
    event.preventDefault();
    const sestavina = vnos.trim().replace(/\s+/g, " ");
    if (!sestavina) {
      setSporocilo("Vnesite ime sestavine.");
      return;
    }
    if (seznam.some((element) => element.toLocaleLowerCase("sl") === sestavina.toLocaleLowerCase("sl"))) {
      setSporocilo("Ta sestavina je že na seznamu.");
      return;
    }
    setSeznam((prejsnji) => [...prejsnji, sestavina]);
    setVnos("");
    setSporocilo("");
  }

  // Odstranimo samo izbrano sestavino s trenutnega seznama.
  function odstraniSestavino(indeks) {
    setSeznam((prejsnji) => prejsnji.filter((_, mesto) => mesto !== indeks));
    setSporocilo("");
  }

  // Recept ustreza, če se vsa njegova imena sestavin ujemajo z domačim seznamom.
  const domacaImena = new Set(seznam.map((sestavina) => imeSestavine(sestavina, prepoznajEnoto)).filter(Boolean));
  const ustrezniRecepti = domacaImena.size === 0 ? [] : recepti.filter((recept) => {
    const potrebne = razdeliSestavine(recept.sestavine || "")
      .map((sestavina) => imeSestavine(sestavina, prepoznajEnoto)).filter(Boolean);
    return potrebne.length > 0 && potrebne.every((ime) => domacaImena.has(ime));
  });

  const stevilo = ustrezniRecepti.length;
  const ostanek = stevilo % 100;
  const nazivStevila = ostanek === 1 ? "recept" : ostanek === 2 ? "recepta" : ostanek === 3 || ostanek === 4 ? "recepti" : "receptov";

  return (
    <section className="sestavine-doma" aria-labelledby="naslov-sestavin-doma">
      <header className="glava-sestavin-doma">
        <span className="ikona-kosare" aria-hidden="true">
          <svg viewBox="0 0 24 24" fill="none" stroke="currentColor" strokeWidth="1.7" strokeLinecap="round" strokeLinejoin="round">
            <path d="M3 10h18l-2 10H5L3 10Zm4 0 4-7m6 7-4-7M9 14v3m6-3v3" />
          </svg>
        </span>
        <div>
          <p className="oznaka">KUHAJ IZ ZALOGE</p>
          <h2 id="naslov-sestavin-doma">Kaj imam doma?</h2>
          <p>Vnesi sestavine iz svoje kuhinje in odkrij, kaj lahko pripraviš.</p>
        </div>
      </header>

      <form className="vnos-sestavin-doma" onSubmit={dodajSestavino}>
        <label htmlFor="sestavina-doma">Dodaj sestavino</label>
        <div>
          <input id="sestavina-doma" value={vnos} onChange={(event) => { setVnos(event.target.value); setSporocilo(""); }} placeholder="Npr. moka, jajca, mleko …" />
          <button className="glavni-gumb" type="submit">＋ Dodaj</button>
        </div>
      </form>
      {sporocilo && <p className="sporocilo-sestavin-doma" role="alert">{sporocilo}</p>}

      {seznam.length > 0 && (
        <div className="izbrane-sestavine-doma">
          <h3>Moje sestavine</h3>
          <ul className="seznam-sestavin-doma">
            {seznam.map((sestavina, indeks) => (
              <li key={sestavina}>
                <span>{sestavina}</span>
                <button type="button" aria-label={`Odstrani: ${sestavina}`} onClick={() => odstraniSestavino(indeks)}>×</button>
              </li>
            ))}
          </ul>
        </div>
      )}

      {seznam.length === 0 ? (
        <div className="prazne-zaloge">
          <p>Dodaj prvo sestavino in tukaj se bodo prikazali predlogi receptov.</p>
        </div>
      ) : (
        <div className="predlogi-doma">
          <div className="glava-predlogov-doma">
            <h3>Recepti zate</h3>
            {!nalaganje && !napaka && <span>{stevilo} {nazivStevila}</span>}
          </div>
          <div aria-live="polite">
            {nalaganje ? <p>Nalagam recepte …</p>
              : napaka ? <p role="alert">{napaka}</p>
              : ustrezniRecepti.length === 0 ? <p className="prazni-predlogi">Ni ustreznih receptov. Poskusi dodati še kakšno sestavino.</p>
              : <div className="mreza-predlogov-doma">{ustrezniRecepti.map((recept) => (
                  <button className="kartica-predloga-doma" type="button" key={recept.id} onClick={() => odpriRecept(recept)}>
                    <span className="slika-predloga-doma">{recept.slika ? <img src={recept.slika} alt="" /> : <span aria-hidden="true">✿</span>}</span>
                    <span className="vsebina-predloga-doma">
                      <small className="oznaka-ujemanja">✓ Imaš vse sestavine</small>
                      <strong>{recept.ime}</strong>
                      <span>{recept.casPriprave ? `${recept.casPriprave} min` : "Čas ni določen"} · {recept.vrstaObroka || "Domači recept"}</span>
                    </span>
                  </button>
                ))}</div>}
          </div>
        </div>
      )}
    </section>
  );
}

export default SestavineDoma;
