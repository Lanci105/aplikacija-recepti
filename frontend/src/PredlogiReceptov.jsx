import { sporociloPredlogov } from "./sporocilaPredlogov";

// Prikaže predlagane recepte na karticah.
function PredlogiReceptov({
  seznam,
  ustrezniRecepti,
  odpriRecept,
  nalaganje,
  napaka,
}) {
  const sporocilo = sporociloPredlogov(seznam, ustrezniRecepti.length);
  const stevilo = ustrezniRecepti.length;
  const ostanek = stevilo % 100;

  const nazivStevila =
    ostanek === 1 ? "recept" :
    ostanek === 2 ? "recepta" :
    ostanek === 3 || ostanek === 4 ? "recepti" :
    "receptov";

  // Med nalaganjem prikažemo obvestilo.
  if (nalaganje && seznam.length > 0) {
    return <p>Nalagam recepte …</p>;
  }

  // Prikažemo napako pri pridobivanju receptov.
  if (napaka && seznam.length > 0) {
    return <p role="alert">{napaka}</p>;
  }

  // Če ni rezultatov, prikažemo sporočilo.
  if (sporocilo) {
    return (
      <div className="prazne-zaloge">
        <p>{sporocilo}</p>
      </div>
    );
  }

  return (
    <section className="predlogi-doma">
      <div className="glava-predlogov-doma">
        <h3>Recepti zate</h3>
        <span>{stevilo} {nazivStevila}</span>
      </div>
      <div className="mreza-predlogov-doma">
        {ustrezniRecepti.map((recept) => (
          <button
            key={recept.id}
            type="button"
            className="kartica-predloga-doma"
            onClick={() => odpriRecept(recept)}
          >
            <span className="slika-predloga-doma">
              {recept.slika ? (
                <img src={recept.slika} alt="" />
              ) : (
                <span aria-hidden="true">✿</span>
              )}
            </span>
            <span className="vsebina-predloga-doma">
              <small className="oznaka-ujemanja">✓ Imaš vse sestavine</small>
              <strong>{recept.ime}</strong>
              <span>
                {recept.casPriprave ? `${recept.casPriprave} min` : "Čas ni določen"}
                {" · "}
                {recept.vrstaObroka || "Domači recept"}
              </span>
            </span>
          </button>
        ))}
      </div>
    </section>
  );
}

export default PredlogiReceptov;
