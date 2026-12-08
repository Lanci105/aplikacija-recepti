
package backend;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.util.List;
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

@ExtendWith(MockitoExtension.class)
class ReceptControllerTest {

    @Mock
    private ReceptRepository receptRepository;

    @Mock
    private KomentarRepository komentarRepository;

    @Mock
    private UporabnikRepository uporabnikRepository;

    @Mock
    private PriljubljenReceptRepository priljubljenRepository;

    @InjectMocks
    private ReceptController receptController;


    //TEST 1: Uspešno pridobivanje vseh receptov
    @Test
    void testPridobiVseRecepte() {
        Recept recept = mock(Recept.class);

        when(receptRepository.findAll())
                .thenReturn(List.of(recept));

        List<Recept> odgovor = receptController.pridobiVse();

        assertEquals(1, odgovor.size());
        assertSame(recept, odgovor.get(0));
    }


    //TEST 2: Uspešno pridobivanje obstoječega recepta
    @Test
    void testPridobiEnegaObstojeciRecept() {
        Recept recept = mock(Recept.class);

        when(receptRepository.findById(1L))
                .thenReturn(Optional.of(recept));

        ResponseEntity<?> odgovor = receptController.pridobiEnega(1L);

        assertEquals(HttpStatus.OK, odgovor.getStatusCode());
        assertSame(recept, odgovor.getBody());
    }


    //TEST 3: Pridobivanje recepta, ki ne obstaja
    @Test
    void testPridobiEnegaNeobstojeciRecept() {
        when(receptRepository.findById(1L))
                .thenReturn(Optional.empty());

        ResponseEntity<?> odgovor = receptController.pridobiEnega(1L);

        assertEquals(HttpStatus.NOT_FOUND, odgovor.getStatusCode());
    }


    //TEST 4: Dodajanje recepta brez prijave
    @Test
    void testDodajReceptBrezPrijave() {
        Recept recept = mock(Recept.class);
        HttpServletRequest request = mock(HttpServletRequest.class);

        when(request.getSession(false)).thenReturn(null);

        ResponseEntity<?> odgovor =
                receptController.dodaj(recept, request);

        assertEquals(HttpStatus.UNAUTHORIZED, odgovor.getStatusCode());

        verify(receptRepository, never()).save(any());
    }
}
