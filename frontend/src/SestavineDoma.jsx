import { useState } from "react";
import "./SestavineDoma.css";
import { poisciRecepte } from "./predlogiReceptov";
import PredlogiReceptov from "./PredlogiReceptov";

// Obrazec za vnos in urejanje seznama domačih sestavin.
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

  // Primerjavo sestavin izvedemo s funkcijo iz ločenega modula.
  const ustrezniRecepti = poisciRecepte(
    seznam, recepti, razdeliSestavine, prepoznajEnoto
  );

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

      <PredlogiReceptov
        seznam={seznam}
        ustrezniRecepti={ustrezniRecepti}
        odpriRecept={odpriRecept}
        nalaganje={nalaganje}
        napaka={napaka}
      />
    </section>
  );
}

export default SestavineDoma;
