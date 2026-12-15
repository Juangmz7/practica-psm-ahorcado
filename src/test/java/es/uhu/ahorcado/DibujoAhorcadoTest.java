package es.uhu.ahorcado;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.HashSet;
import java.util.Set;
import org.junit.jupiter.api.Test;

class DibujoAhorcadoTest {

    @Test
    void cadaErrorCambiaElDibujo() {
        DibujoAhorcado dibujo = new DibujoAhorcado();
        Set<String> dibujos = new HashSet<>();
        for (int errores = 0; errores <= Partida.MAX_ERRORES; errores++) {
            dibujos.add(dibujo.dibujar(errores));
        }
        assertEquals(Partida.MAX_ERRORES + 1, dibujos.size());
    }
}
