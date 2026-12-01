package ut1IntroProg;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class Ejercicio35NumParTest {

    @Test
    @DisplayName("Números pares positivos y negativos")
    void testNumerosPares() {
        assertTrue(Ejercicio35NumPar.esPar(4), "4 debe ser par");
        assertTrue(Ejercicio35NumPar.esPar(0), "0 debe ser par");
        assertTrue(Ejercicio35NumPar.esPar(-2), "-2 debe ser par");
    }

    @Test
    @DisplayName("Números impares positivos y negativos")
    void testNumerosImpares() {
        assertFalse(Ejercicio35NumPar.esPar(7), "7 debe ser impar");
        assertFalse(Ejercicio35NumPar.esPar(1), "1 debe ser impar");
        assertFalse(Ejercicio35NumPar.esPar(-3), "-3 debe ser impar");
    }
}