package ut3FundaPOO;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class CuentaBancariaTestTest {

	@Test
    public void testOperacionesCuentaBancaria() {
        // 1. Crear una cuenta a tu nombre con saldo inicial 1000€
        // (Cambia "Juan Pérez" por tu nombre)
        CuentaBancaria cuenta = new CuentaBancaria("Juan Pérez", 1000.0);

        // 2. Ingresa 500€
        cuenta.ingresar(500.0);

        // 3. Retira 200€
        cuenta.retirar(200.0);

        // Comprobación con JUnit (1000 + 500 - 200 = 1300.0)
        assertEquals(1300.0, cuenta.getSaldo(), 0.001, "El saldo final debería ser 1300.0€");
        assertEquals("Juan Pérez", cuenta.getTitular());

        // Mostrar mensaje final con el formato solicitado
        System.out.println("El saldo actual de " + cuenta.getTitular() + " es: " + cuenta.getSaldo() + "€");
    }

    @Test
    public void testCasosLimite() {
        CuentaBancaria cuenta = new CuentaBancaria("Juan Pérez", 1000.0);

        // Intentar ingresar cantidad negativa (no debe modificar el saldo)
        cuenta.ingresar(-100.0);
        assertEquals(1000.0, cuenta.getSaldo(), 0.001);

        // Intentar retirar más dinero del disponible (no debe modificar el saldo)
        cuenta.retirar(1500.0);
        assertEquals(1000.0, cuenta.getSaldo(), 0.001);

        // Intentar retirar cantidad negativa (no debe modificar el saldo)
        cuenta.retirar(-50.0);
        assertEquals(1000.0, cuenta.getSaldo(), 0.001);
    }

}
