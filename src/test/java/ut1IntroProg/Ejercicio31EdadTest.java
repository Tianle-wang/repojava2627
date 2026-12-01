package ut1IntroProg;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

class Ejercicio31EdadTest {

    @Test
    void testEdadNormal() {
        assertEquals(21, Ejercicio31Edad.calcularEdadProximoAnio(20));
    }

    @Test
    void testEdadCero() {
        assertEquals(1, Ejercicio31Edad.calcularEdadProximoAnio(0));
    }

    @Test
    void testEdadAvanzada() {
        assertEquals(100, Ejercicio31Edad.calcularEdadProximoAnio(99));
    }
}