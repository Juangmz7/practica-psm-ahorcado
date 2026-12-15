package es.uhu.ahorcado;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Random;
import org.junit.jupiter.api.Test;

class BancoPalabrasTest {

    @Test
    void eligeUnaPalabraDeLaLista() {
        BancoPalabras banco = new BancoPalabras(new Random());
        for (int i = 0; i < 100; i++) {
            assertTrue(banco.getPalabras().contains(banco.elegirPalabra()));
        }
    }

    @Test
    void lasPalabrasSoloTienenLetrasMinusculasSinTilde() {
        for (String palabra : new BancoPalabras(new Random()).getPalabras()) {
            assertTrue(palabra.matches("[a-z]+"), palabra);
        }
    }
}
