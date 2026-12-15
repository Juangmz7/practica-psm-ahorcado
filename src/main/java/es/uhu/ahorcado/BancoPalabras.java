package es.uhu.ahorcado;

import java.util.List;
import java.util.Random;

/** Conjunto fijo de palabras del que el sistema elige una al azar. */
public class BancoPalabras {

    private static final List<String> PALABRAS = List.of(
            "ordenador", "teclado", "pantalla", "programa", "variable",
            "metodo", "clase", "objeto", "calidad", "medida",
            "defecto", "prueba", "proyecto", "esfuerzo", "universidad");

    private final Random random;

    public BancoPalabras(Random random) {
        this.random = random;
    }

    public String elegirPalabra() {
        return PALABRAS.get(random.nextInt(PALABRAS.size()));
    }

    public List<String> getPalabras() {
        return PALABRAS;
    }
}
