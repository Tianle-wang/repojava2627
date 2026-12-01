package ut1IntroProg;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

class Ejercicio34CircunferenciaTest {

    @Test
    void testCalcularLongitudRadioUno() {
        assertEquals(6.2832, Ejercicio34Circunferencia.calcularLongitud(1.0), 0.001);
    }

    @Test
    void testCalcularLongitudRadioCero() {
        assertEquals(0.0, Ejercicio34Circunferencia.calcularLongitud(0.0), 0.001);
    }

    @Test
    void testCalcularLongitudRadioCinco() {
        assertEquals(31.416, Ejercicio34Circunferencia.calcularLongitud(5.0), 0.001);
    }

    @Test
    void testCalcularAreaRadioUno() {
        assertEquals(3.1416, Ejercicio34Circunferencia.calcularArea(1.0), 0.001);
    }

    @Test
    void testCalcularAreaRadioCero() {
        assertEquals(0.0, Ejercicio34Circunferencia.calcularArea(0.0), 0.001);
    }

    @Test
    void testCalcularAreaRadioDos() {
        assertEquals(12.5664, Ejercicio34Circunferencia.calcularArea(2.0), 0.001);
    }
}