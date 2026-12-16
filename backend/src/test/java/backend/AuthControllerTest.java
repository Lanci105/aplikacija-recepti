package backend;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import static org.mockito.ArgumentMatchers.any;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;

@ExtendWith(MockitoExtension.class)
class AuthControllerTest {

    @Mock
    private UporabnikRepository uporabnikRepository; //ponarejen repozitorij

    @InjectMocks
    private AuthController authController; //kontroler za fake repozitorij

    // Test 1: preveri, da uspešna registracija shrani normalizirano e-pošto in zgoščeno geslo.
    @Test
    void registracijaUstvariUporabnikaInNeRazkrijeGesla() {
        when(uporabnikRepository.existsByEmail("lana@example.com")).thenReturn(false);
        when(uporabnikRepository.save(any(Uporabnik.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        ResponseEntity<?> odgovor = authController.registracija(
                new AuthController.RegistracijaZahteva(
                        " Lana ", " LANA@EXAMPLE.COM ", "skrivnost123", "skrivnost123"));

        ArgumentCaptor<Uporabnik> shranjeniUporabnik = ArgumentCaptor.forClass(Uporabnik.class);
        verify(uporabnikRepository).save(shranjeniUporabnik.capture());
        Uporabnik uporabnik = shranjeniUporabnik.getValue();

        assertEquals(HttpStatus.CREATED, odgovor.getStatusCode());
        assertEquals("Lana", uporabnik.getIme());
        assertEquals("lana@example.com", uporabnik.getEmail());
        assertNotEquals("skrivnost123", uporabnik.getGesloHash());
        assertTrue(new BCryptPasswordEncoder().matches("skrivnost123", uporabnik.getGesloHash()));
        assertInstanceOf(AuthController.JavniUporabnik.class, odgovor.getBody());
    }

    //Test 2: neujemajoči gesli morata ustaviti registracijo, preden se karkoli shrani.
    @Test
    void registracijaZNeujemajocimaGeslomaVrneNapako() {
        ResponseEntity<?> odgovor = authController.registracija(
                new AuthController.RegistracijaZahteva(
                        "Lana", "lana@example.com", "skrivnost123", "drugoGeslo123"));

        assertEquals(HttpStatus.BAD_REQUEST, odgovor.getStatusCode());
        verify(uporabnikRepository, never()).save(any(Uporabnik.class));
        verify(uporabnikRepository, never()).existsByEmail(any());
    }

    // Test 3: podvojen e-poštni naslov mora vrniti konflikt in ne sme ustvariti drugega računa.
    @Test
    void registracijaZObstojecimEmailomVrneKonflikt() {
        when(uporabnikRepository.existsByEmail("lana@example.com")).thenReturn(true);

        ResponseEntity<?> odgovor = authController.registracija(
                new AuthController.RegistracijaZahteva(
                        "Lana", "LANA@example.com", "skrivnost123", "skrivnost123"));

        assertEquals(HttpStatus.CONFLICT, odgovor.getStatusCode());
        verify(uporabnikRepository, never()).save(any(Uporabnik.class));
    }

    // Test 4: pravilni podatki morajo ustvariti sejo, ki vsebuje samo ID uporabnika.
    @Test
    void prijavaSPravilnimGeslomUstvariSejo() {
        String hashGesla = new BCryptPasswordEncoder().encode("skrivnost123");
        Uporabnik uporabnik = mock(Uporabnik.class);
        when(uporabnik.getId()).thenReturn(5L);
        when(uporabnik.getIme()).thenReturn("Lana");
        when(uporabnik.getEmail()).thenReturn("lana@example.com");
        when(uporabnik.getGesloHash()).thenReturn(hashGesla);
        HttpServletRequest zahteva = org.mockito.Mockito.mock(HttpServletRequest.class);
        HttpSession seja = org.mockito.Mockito.mock(HttpSession.class);
        when(uporabnikRepository.findByEmail("lana@example.com")).thenReturn(Optional.of(uporabnik));
        when(zahteva.getSession(true)).thenReturn(seja);

        ResponseEntity<?> odgovor = authController.prijava(
                new AuthController.PrijavaZahteva("LANA@example.com", "skrivnost123"), zahteva);

        assertEquals(HttpStatus.OK, odgovor.getStatusCode());
        assertInstanceOf(AuthController.JavniUporabnik.class, odgovor.getBody());
        AuthController.JavniUporabnik javniUporabnik = (AuthController.JavniUporabnik) odgovor.getBody();
        assertEquals(5L, javniUporabnik.id());
        verify(zahteva).changeSessionId();
        verify(seja).setAttribute("uporabnikId", 5L);
    }

}
