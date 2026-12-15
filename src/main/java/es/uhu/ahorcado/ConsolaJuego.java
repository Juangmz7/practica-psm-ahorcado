package es.uhu.ahorcado;

import java.io.PrintStream;
import java.util.Scanner;

/** Entrada y salida por consola de una partida contra el sistema. */
public class ConsolaJuego {

    private final Scanner entrada;
    private final PrintStream salida;
    private final DibujoAhorcado dibujo = new DibujoAhorcado();

    public ConsolaJuego(Scanner entrada, PrintStream salida) {
        this.entrada = entrada;
        this.salida = salida;
    }

    public void jugar(Partida partida) {
        salida.println("=== JUEGO DEL AHORCADO ===");
        while (!partida.haTerminado()) {
            mostrarEstado(partida);
            char letra = pedirLetra();
            if (partida.probarLetra(letra)) {
                salida.println("Bien, la letra esta en la palabra.");
            } else {
                salida.println("La letra no esta en la palabra.");
            }
        }
        mostrarResultado(partida);
    }

    private void mostrarEstado(Partida partida) {
        salida.println();
        salida.println(dibujo.dibujar(partida.getErrores()));
        salida.println("Palabra: " + partida.getPalabraOculta());
        salida.println("Letras falladas: " + partida.getFalladas());
        salida.println("Intentos restantes: " + partida.getIntentosRestantes());
    }

    private char pedirLetra() {
        while (true) {
            salida.print("Introduce una letra: ");
            String texto = entrada.nextLine().trim();
            if (texto.length() == 1 && Character.isLetter(texto.charAt(0))) {
                return texto.charAt(0);
            }
            salida.println("Debes escribir una sola letra.");
        }
    }

    private void mostrarResultado(Partida partida) {
        salida.println();
        salida.println(dibujo.dibujar(partida.getErrores()));
        if (partida.haGanado()) {
            salida.println("Has ganado! La palabra era: " + partida.getPalabra());
        } else {
            salida.println("Has perdido. La palabra era: " + partida.getPalabra());
        }
    }
}
