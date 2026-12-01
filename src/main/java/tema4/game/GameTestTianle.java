package tema4.game;

import java.util.Random;
import pio.daw.catalog.game.GameException;
import pio.daw.catalog.game.GameUtil;
import pio.daw.catalog.game.GameUtil.GameOptions;

public class GameTestTianle {

    public static void main(String[] args) {
        Random random = new Random();
        
        // Esto obtiene automáticamente las 3 opciones de la librería (0, 1 y 2)
        GameOptions[] opciones = GameOptions.values();

        // 1. En un bucle de 1 a 10
        for (int i = 1; i <= 10; i++) {
            try {
                // 2. Jugador 1: aleatorio de 3 números (0, 1 o 2)
                int numJugador1 = random.nextInt(3);
                GameOptions jugada1 = opciones[numJugador1];

                // 3. Jugador 2: aleatorio de 3 números (0, 1 o 2)
                int numJugador2 = random.nextInt(3);
                GameOptions jugada2 = opciones[numJugador2];

                // 4. Llamar a la función de GameUtil
                var resultado = GameUtil.rockPaperScissors(jugada1, jugada2);

                // 5. Mostrar resultado
                System.out.println("Ronda " + i + ": J1 (" + jugada1 + ") vs J2 (" + jugada2 + ") -> Ganador: " + resultado);

            } catch (GameException e) {
                System.out.println("Error en la ronda " + i + ": " + e.getMessage());
            }
        }
    }
}