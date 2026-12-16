// Pogoste oblike slovenskih besed poenotimo.
const oblike = {
    moke: "moka",
    moko: "moka",
    mleka: "mleko",
    mleku: "mleko",
    jajca: "jajce",
    jajci: "jajce",
    jajc: "jajce",
    jajce: "jajce",
    sladkorja: "sladkor",
    soli: "sol",
    olja: "olje",
    masla: "maslo",
    cebule: "cebula",
    cebulo: "cebula",
    paradiznika: "paradiznik",
    paradizniki: "paradiznik",
    cesna: "cesen",
};

// Pripravi ime sestavine za primerjavo.
function imeSestavine(besedilo, prepoznajEnoto) {
    let ime = String(besedilo || "").trim();

    // Odstranimo začetno količino.
    const kolicina = ime.match(/^\d+(?:[.,/]\d+)?\s*/);

    if (kolicina) {
        ime = ime.slice(kolicina[0].length);

        // Odstranimo prepoznano mersko enoto.
        const enota = prepoznajEnoto(ime);

        if (enota) {
            ime = ime.slice(enota.dolzina).trim();
        }
    }

    // Poenotimo velike in male črke ter šumnike.
    ime = ime
        .toLocaleLowerCase("sl")
        .normalize("NFD")
        .replace(/[\u0300-\u036f]/g, "")
        .replace(/\s+/g, " ")
        .trim();

    return oblike[ime] || ime;
}

// Poišče recepte, za katere ima uporabnik vse sestavine.
export function poisciRecepte(
    seznam,
    recepti,
    razdeliSestavine,
    prepoznajEnoto
) {
    const domacaImena = new Set(
        seznam
            .map((sestavina) =>
                imeSestavine(sestavina, prepoznajEnoto)
            )
            .filter(Boolean)
    );

    if (domacaImena.size === 0) {
        return [];
    }

    return recepti.filter((recept) => {
        const potrebne = razdeliSestavine(
            recept.sestavine || ""
        )
            .map((sestavina) =>
                imeSestavine(sestavina, prepoznajEnoto)
            )
            .filter(Boolean);

        // Recept ustreza, če ima uporabnik vse sestavine.
        return (
            potrebne.length > 0 &&
            potrebne.every((ime) => domacaImena.has(ime))
        );
    });
}
