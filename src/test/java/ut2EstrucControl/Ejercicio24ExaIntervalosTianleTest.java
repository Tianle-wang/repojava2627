package ut2EstrucControl;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

import ut2EstrucControl.exaut2.Ejercicio24ExaIntervalosTianle;

public class Ejercicio24ExaIntervalosTianleTest {

    @Test
    void testSuma() {
        assertEquals(25,Ejercicio24ExaIntervalosTianle.suma(3, 7));
    }

    @Test
    void testSumaUnSoloNumero() {
        assertEquals(5,
        		Ejercicio24ExaIntervalosTianle.suma(5, 5));
    }

    @Test
    void testMedia() {
        assertEquals(5.0,
        		Ejercicio24ExaIntervalosTianle.media(3, 7));
    }

    @Test
    void testMediaDecimal() {
        assertEquals(2.5,
        		Ejercicio24ExaIntervalosTianle.media(1, 4));
    }
}

