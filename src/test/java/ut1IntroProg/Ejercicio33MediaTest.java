package ut1IntroProg;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class Ejercicio33MediaTest {

    @Test
    void deberiaCalcularMediaDeDosEnteros() {
        assertEquals(7.0,
                Ejercicio33Media.calcularMedia(6, 8),
                0.001);
    }

    @Test
    void deberiaCalcularMediaConDecimales() {
        assertEquals(7.75,
                Ejercicio33Media.calcularMedia(7.5, 8.0),
                0.001);
    }

    @Test
    void deberiaCalcularMediaConCeros() {
        assertEquals(0.0,
                Ejercicio33Media.calcularMedia(0, 0),
                0.001);
    }

    @Test
    void deberiaCalcularMediaDeNotasMaximas() {
        assertEquals(10.0,
                Ejercicio33Media.calcularMedia(10, 10),
                0.001);
    }

    @Test
    void deberiaCalcularMediaDeNotasDistintas() {
        assertEquals(5.5,
                Ejercicio33Media.calcularMedia(4, 7),
                0.001);
    }
}
