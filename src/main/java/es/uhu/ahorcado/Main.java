package es.uhu.ahorcado;

import java.util.Random;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        ConsolaJuego consola = new ConsolaJuego(new Scanner(System.in), System.out);
        if (consola.elegirModo() == 1) {
            BancoPalabras banco = new BancoPalabras(new Random());
            consola.jugar(new Partida(banco.elegirPalabra()));
        } else {
            consola.jugarCompeticion();
        }
    }
}
