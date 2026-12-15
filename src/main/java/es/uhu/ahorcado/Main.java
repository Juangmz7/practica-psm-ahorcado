package es.uhu.ahorcado;

import java.util.Random;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        BancoPalabras banco = new BancoPalabras(new Random());
        Partida partida = new Partida(banco.elegirPalabra());
        ConsolaJuego consola = new ConsolaJuego(new Scanner(System.in), System.out);
        consola.jugar(partida);
    }
}
