package es.uhu.ahorcado;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;

import org.junit.jupiter.api.Test;

class ConsolaJuegoTest {

    private static String ejecutar(String entrada, boolean competicion) {
        ByteArrayOutputStream bytes = new ByteArrayOutputStream();
        PrintStream salida = new PrintStream(bytes, true, StandardCharsets.UTF_8);
        ConsolaJuego consola = new ConsolaJuego(new Scanner(entrada), salida);
        if (competicion) {
            consola.jugarCompeticion();
        } else {
            consola.jugar(new Partida("sol"));
        }
        return bytes.toString(StandardCharsets.UTF_8);
    }

    @Test
    void laPalabraSecretaSoloAdmiteLetrasYAlMenosDos() {
        assertTrue(ConsolaJuego.esPalabraValida("casa"));
        assertFalse(ConsolaJuego.esPalabraValida("a"));
        assertFalse(ConsolaJuego.esPalabraValida(""));
        assertFalse(ConsolaJuego.esPalabraValida("ca sa"));
        assertFalse(ConsolaJuego.esPalabraValida("casa1"));
    }

    @Test
    void competicionCompletaDeDosJugadores() {
        // Luis acierta la 1 y la 3, Ana acierta la 2 y falla la 4,
        // que propuso Luis: Luis llega a 3 victorias.
        String entrada = String.join("\n",
                "Ana", "Luis",
                "x", "oso", "o", "s",            // 1: propone Ana (palabra invalida y luego oso), Luis acierta
                "sol", "s", "o", "l",            // 2: propone Luis, Ana acierta
                "pan", "p", "a", "n",            // 3: propone Ana, Luis acierta
                "mar", "b", "c", "d", "e", "f", "g") + "\n"; // 4: propone Luis, Ana pierde
        String salida = ejecutar(entrada, true);
        assertTrue(salida.contains("La palabra debe tener al menos 2 letras"));
        assertTrue(salida.contains("Marcador: Ana 0 - 1 Luis"));
        assertTrue(salida.contains("Marcador: Ana 1 - 3 Luis"));
        assertTrue(salida.contains("Gana la competicion: Luis"));
    }

    @Test
    void contraElSistemaAvisaDeLetraRepetidaSinGastarIntento() {
        String salida = ejecutar("z\nz\ns\no\nl\n", false);
        assertTrue(salida.contains("Ya habias probado esa letra"));
        assertTrue(salida.contains("Has ganado! La palabra era: sol"));
        assertFalse(salida.contains("Intentos restantes: 4"));
    }
}
