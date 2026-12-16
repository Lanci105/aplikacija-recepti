// Pripravi sporočilo glede na rezultate iskanja.
export function sporociloPredlogov(seznam, steviloReceptov) {

    // Uporabnik še ni vnesel sestavin.
    if (seznam.length === 0) {
        return "Dodaj prvo sestavino in tukaj se bodo prikazali predlogi receptov.";
    }

    // Noben recept ne ustreza sestavinam.
    if (steviloReceptov === 0) {
        return "Ni ustreznih receptov. Poskusi dodati še kakšno sestavino.";
    }

    // Če obstajajo rezultati, obvestilo ni potrebno.
    return "";
}
