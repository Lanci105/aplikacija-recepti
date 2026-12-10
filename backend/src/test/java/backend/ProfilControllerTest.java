package backend;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.Optional;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

@ExtendWith(MockitoExtension.class)
class ProfilControllerTest {
    @Mock
    private UporabnikRepository uporabnikRepository;

    @Mock
    private ReceptRepository receptRepository;

    @Mock
    private PriljubljenReceptRepository priljubljenRepository;

    @Mock
    private KomentarRepository komentarRepository;

    @InjectMocks
    private ProfilController profilController;

    @InjectMocks
    private AuthController authController;

    // Test 1: uspešna prijava recept shrani med uporabnikove priljubljene.
    @Test
    void dodajMedPriljubljeneShraniObstojeciRecept() {
        Uporabnik uporabnik = mock(Uporabnik.class);
        when(uporabnik.getId()).thenReturn(7L);
        Recept recept = mock(Recept.class);
        HttpServletRequest zahteva = mock(HttpServletRequest.class);
        HttpSession seja = mock(HttpSession.class);
        when(zahteva.getSession(false)).thenReturn(seja);
        when(seja.getAttribute("uporabnikId")).thenReturn(7L);
        when(uporabnikRepository.findById(7L)).thenReturn(Optional.of(uporabnik));
        when(receptRepository.findById(12L)).thenReturn(Optional.of(recept));
        when(priljubljenRepository.findByUporabnik_IdAndRecept_Id(7L, 12L)).thenReturn(Optional.empty());

        ResponseEntity<?> odgovor = profilController.dodajMedPriljubljene(12L, zahteva);

        assertEquals(HttpStatus.NO_CONTENT, odgovor.getStatusCode());
        verify(priljubljenRepository).save(any(PriljubljenRecept.class));
    }

    // Test 2: recept, ki ne obstaja, vrne 404 in se ne shrani med priljubljene.
    @Test
    void dodajMedPriljubljeneZavrneNeobstojeciRecept() {
        Uporabnik uporabnik = mock(Uporabnik.class);
        HttpServletRequest zahteva = mock(HttpServletRequest.class);
        HttpSession seja = mock(HttpSession.class);
        when(zahteva.getSession(false)).thenReturn(seja);
        when(seja.getAttribute("uporabnikId")).thenReturn(7L);
        when(uporabnikRepository.findById(7L)).thenReturn(Optional.of(uporabnik));
        when(receptRepository.findById(404L)).thenReturn(Optional.empty());

        ResponseEntity<?> odgovor = profilController.dodajMedPriljubljene(404L, zahteva);

        assertEquals(HttpStatus.NOT_FOUND, odgovor.getStatusCode());
        verify(priljubljenRepository, never()).save(any());
    }

    // Test 3: uspešna posodobitev obreže ime in normalizira e-poštni naslov.
    @Test
    void posodobiProfilNormaliziraImeInEmail() {
        Uporabnik uporabnik = mock(Uporabnik.class);
        when(uporabnik.getId()).thenReturn(7L);
        when(uporabnik.getIme()).thenReturn("Ivona");
        when(uporabnik.getEmail()).thenReturn("ivona@example.com");
        HttpServletRequest zahteva = mock(HttpServletRequest.class);
        HttpSession seja = mock(HttpSession.class);
        when(zahteva.getSession(false)).thenReturn(seja);
        when(seja.getAttribute("uporabnikId")).thenReturn(7L);
        when(uporabnikRepository.findById(7L)).thenReturn(Optional.of(uporabnik));
        when(uporabnikRepository.existsByEmailAndIdNot("ivona@example.com", 7L)).thenReturn(false);
        when(uporabnikRepository.save(any(Uporabnik.class))).thenReturn(uporabnik);
        var zahtevaProfila = new AuthController.PosodobitevProfilaZahteva("  Ivona  ", " IVONA@example.com ", null, null);

        ResponseEntity<?> odgovor = authController.posodobiProfil(zahtevaProfila, zahteva);

        assertEquals(HttpStatus.OK, odgovor.getStatusCode());
        verify(uporabnik).setIme("Ivona");
        verify(uporabnik).setEmail("ivona@example.com");
        verify(uporabnikRepository).save(uporabnik);
    }

    // Test 4: napačno trenutno geslo zavrne spremembo in prepreči shranjevanje.
    @Test
    void posodobiProfilZavrneSprememboGeslaObNapacnemTrenutnemGeslu() {
        String hash = new BCryptPasswordEncoder().encode("pravilnoGeslo");
        Uporabnik uporabnik = mock(Uporabnik.class);
        when(uporabnik.getGesloHash()).thenReturn(hash);
        HttpServletRequest zahteva = mock(HttpServletRequest.class);
        HttpSession seja = mock(HttpSession.class);
        when(zahteva.getSession(false)).thenReturn(seja);
        when(seja.getAttribute("uporabnikId")).thenReturn(7L);
        when(uporabnikRepository.findById(7L)).thenReturn(Optional.of(uporabnik));
        when(uporabnikRepository.existsByEmailAndIdNot("novo@example.com", 7L)).thenReturn(false);
        var zahtevaProfila = new AuthController.PosodobitevProfilaZahteva("Ivona", "novo@example.com", "napacno", "novoGeslo123");

        ResponseEntity<?> odgovor = authController.posodobiProfil(zahtevaProfila, zahteva);

        assertEquals(HttpStatus.BAD_REQUEST, odgovor.getStatusCode());
        verify(uporabnikRepository, never()).save(any());
    }
}
