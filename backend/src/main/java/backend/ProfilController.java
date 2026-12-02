package backend;

import java.util.List;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;

@RestController
@RequestMapping("/api/profil")
public class ProfilController {
    private static final String SESSION_USER_ID = "uporabnikId";
    private final UporabnikRepository uporabnikRepository;
    private final ReceptRepository receptRepository;
    private final PriljubljenReceptRepository priljubljenRepository;
    private final KomentarRepository komentarRepository;

    public ProfilController(UporabnikRepository uporabnikRepository, ReceptRepository receptRepository,
                            PriljubljenReceptRepository priljubljenRepository, KomentarRepository komentarRepository) {
        this.uporabnikRepository = uporabnikRepository;
        this.receptRepository = receptRepository;
        this.priljubljenRepository = priljubljenRepository;
        this.komentarRepository = komentarRepository;
    }

    @GetMapping("/moji-recepti")
    public ResponseEntity<?> mojiRecepti(HttpServletRequest zahteva) {
        Uporabnik uporabnik = prijavljeniUporabnik(zahteva);
        if (uporabnik == null) return neprijavljen();
        return ResponseEntity.ok(receptRepository.findByAvtor_IdOrderByIdDesc(uporabnik.getId()));
    }

    @GetMapping("/priljubljeni")
    @Transactional(readOnly = true)
    public ResponseEntity<?> priljubljeni(HttpServletRequest zahteva) {
        Uporabnik uporabnik = prijavljeniUporabnik(zahteva);
        if (uporabnik == null) return neprijavljen();
        List<Recept> recepti = priljubljenRepository.findByUporabnik_IdOrderByIdDesc(uporabnik.getId())
                .stream().map(PriljubljenRecept::getRecept).toList();
        return ResponseEntity.ok(recepti);
    }

    @PostMapping("/priljubljeni/{receptId}")
    public ResponseEntity<?> dodajMedPriljubljene(@PathVariable Long receptId, HttpServletRequest zahteva) {
        Uporabnik uporabnik = prijavljeniUporabnik(zahteva);
        if (uporabnik == null) return neprijavljen();
        Recept recept = receptRepository.findById(receptId).orElse(null);
        if (recept == null) return ResponseEntity.notFound().build();
        if (priljubljenRepository.findByUporabnik_IdAndRecept_Id(uporabnik.getId(), receptId).isEmpty()) {
            priljubljenRepository.save(new PriljubljenRecept(uporabnik, recept));
        }
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }

    @DeleteMapping("/priljubljeni/{receptId}")
    @Transactional
    public ResponseEntity<?> odstraniIzPriljubljenih(@PathVariable Long receptId, HttpServletRequest zahteva) {
        Uporabnik uporabnik = prijavljeniUporabnik(zahteva);
        if (uporabnik == null) return neprijavljen();
        priljubljenRepository.findByUporabnik_IdAndRecept_Id(uporabnik.getId(), receptId)
                .ifPresent(priljubljenRepository::delete);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/racun")
    @Transactional
    public ResponseEntity<?> izbrisiProfil(HttpServletRequest zahteva) {
        HttpSession seja = zahteva.getSession(false);
        Uporabnik uporabnik = prijavljeniUporabnik(zahteva);
        if (uporabnik == null) return neprijavljen();

        Long uporabnikId = uporabnik.getId();
        List<Recept> mojiRecepti = receptRepository.findByAvtor_IdOrderByIdDesc(uporabnikId);
        komentarRepository.deleteByAvtor_Id(uporabnikId);
        priljubljenRepository.deleteByUporabnik_Id(uporabnikId);
        for (Recept recept : mojiRecepti) {
            komentarRepository.deleteByRecept_Id(recept.getId());
            priljubljenRepository.deleteByRecept_Id(recept.getId());
        }
        receptRepository.deleteAll(mojiRecepti);
        uporabnikRepository.delete(uporabnik);
        if (seja != null) seja.invalidate();
        return ResponseEntity.noContent().build();
    }

    private Uporabnik prijavljeniUporabnik(HttpServletRequest zahteva) {
        HttpSession seja = zahteva.getSession(false);
        if (seja == null || !(seja.getAttribute(SESSION_USER_ID) instanceof Long id)) return null;
        return uporabnikRepository.findById(id).orElse(null);
    }

    private ResponseEntity<Map<String, String>> neprijavljen() {
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(Map.of("sporocilo", "Za uporabo profila se prijavi."));
    }
}
