package es.uhu.ahorcado;

import java.io.PrintStream;
import java.util.Scanner;

/** Entrada y salida por consola: partida contra el sistema y competicion de dos jugadores. */
public class ConsolaJuego {

    /** Lineas en blanco para que el adivinador no vea la palabra escrita. */
    private static final int LINEAS_OCULTAR = 50;

    private final Scanner entrada;
    private final PrintStream salida;
    private final DibujoAhorcado dibujo = new DibujoAhorcado();

    public ConsolaJuego(Scanner entrada, PrintStream salida) {
        this.entrada = entrada;
        this.salida = salida;
    }

    /** Muestra el menu y devuelve 1 (contra el sistema) o 2 (dos jugadores). */
    public int elegirModo() {
        salida.println("=== JUEGO DEL AHORCADO ===");
        salida.println("1. Contra el sistema");
        salida.println("2. Dos jugadores (al mejor de " + Competicion.PARTIDAS + ")");
        while (true) {
            salida.print("Elige modo: ");
            String texto = entrada.nextLine().trim();
            if (texto.equals("1") || texto.equals("2")) {
                return Integer.parseInt(texto);
            }
            salida.println("Escribe 1 o 2.");
        }
    }

    public void jugar(Partida partida) {
        while (!partida.haTerminado()) {
            mostrarEstado(partida);
            char letra = pedirLetra();
            if (partida.yaProbada(letra)) {
                salida.println("Ya habias probado esa letra. No cuenta como intento.");
            } else if (partida.probarLetra(letra)) {
                salida.println("Bien, la letra esta en la palabra.");
            } else {
                salida.println("La letra no esta en la palabra.");
            }
        }
        mostrarResultado(partida);
    }

    public void jugarCompeticion() {
        Competicion competicion = new Competicion(pedirNombre(1), pedirNombre(2));
        while (!competicion.haTerminado()) {
            salida.println();
            salida.println("--- Partida " + (competicion.getPartidasJugadas() + 1) + " ---");
            salida.println(competicion.getProponente() + " propone la palabra. "
                    + competicion.getAdivinador() + ", no mires.");
            Partida partida = new Partida(pedirPalabraSecreta());
            ocultarPantalla();
            salida.println(competicion.getAdivinador() + " adivina la palabra.");
            jugar(partida);
            competicion.registrarPartida(partida);
            salida.println("Marcador: " + competicion.getMarcador());
        }
        salida.println();
        salida.println("Gana la competicion: " + competicion.getGanador());
    }

    /** Una palabra es valida si tiene al menos dos letras y solo letras. */
    public static boolean esPalabraValida(String palabra) {
        if (palabra.length() < 2) {
            return false;
        }
        for (char letra : palabra.toCharArray()) {
            if (!Character.isLetter(letra)) {
                return false;
            }
        }
        return true;
    }

    private String pedirNombre(int numero) {
        while (true) {
            salida.print("Nombre del jugador " + numero + ": ");
            String nombre = entrada.nextLine().trim();
            if (!nombre.isEmpty()) {
                return nombre;
            }
            salida.println("El nombre no puede estar vacio.");
        }
    }

    private String pedirPalabraSecreta() {
        while (true) {
            salida.print("Palabra secreta: ");
            String palabra = entrada.nextLine().trim();
            if (esPalabraValida(palabra)) {
                return palabra;
            }
            salida.println("La palabra debe tener al menos 2 letras y solo letras.");
        }
    }

    private void ocultarPantalla() {
        for (int i = 0; i < LINEAS_OCULTAR; i++) {
            salida.println();
        }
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
