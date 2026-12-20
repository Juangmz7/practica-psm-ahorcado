package es.uhu.ahorcado;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PartidaTest {

    @Test
    void alEmpezarMuestraUnGuionPorLetra() {
        assertEquals("_ _ _ _", new Partida("casa").getPalabraOculta());
    }

    @Test
    void laLetraAcertadaSaleEnTodasSusPosiciones() {
        Partida partida = new Partida("casa");
        assertTrue(partida.probarLetra('a'));
        assertEquals("_ a _ a", partida.getPalabraOculta());
        assertEquals(0, partida.getErrores());
    }

    @Test
    void noDistingueMayusculasDeMinusculas() {
        Partida partida = new Partida("Casa");
        assertTrue(partida.probarLetra('C'));
        assertEquals("c _ _ _", partida.getPalabraOculta());
    }

    @Test
    void laLetraFalladaSumaUnError() {
        Partida partida = new Partida("casa");
        assertFalse(partida.probarLetra('z'));
        assertEquals(1, partida.getErrores());
        assertEquals(5, partida.getIntentosRestantes());
        assertEquals(List.of('z'), partida.getFalladas());
    }

    @Test
    void ganaAlDescubrirTodasLasLetras() {
        Partida partida = new Partida("casa");
        partida.probarLetra('c');
        partida.probarLetra('a');
        assertFalse(partida.haTerminado());
        partida.probarLetra('s');
        assertTrue(partida.haGanado());
        assertTrue(partida.haTerminado());
        assertFalse(partida.haPerdido());
    }

    @Test
    void repetirUnaLetraFalladaNoSumaError() {
        Partida partida = new Partida("casa");
        partida.probarLetra('z');
        partida.probarLetra('z');
        partida.probarLetra('Z');
        assertEquals(1, partida.getErrores());
        assertEquals(List.of('z'), partida.getFalladas());
    }

    @Test
    void repetirUnaLetraAcertadaNoSumaError() {
        Partida partida = new Partida("casa");
        assertTrue(partida.probarLetra('a'));
        assertTrue(partida.probarLetra('a'));
        assertEquals(0, partida.getErrores());
    }

    @Test
    void yaProbadaSoloParaLetrasProbadas() {
        Partida partida = new Partida("casa");
        assertFalse(partida.yaProbada('c'));
        partida.probarLetra('c');
        partida.probarLetra('z');
        assertTrue(partida.yaProbada('c'));
        assertTrue(partida.yaProbada('Z'));
        assertFalse(partida.yaProbada('s'));
    }

    @Test
    void pierdeAlSextoError() {
        Partida partida = new Partida("casa");
        for (char letra : "zxwvt".toCharArray()) {
            partida.probarLetra(letra);
        }
        assertFalse(partida.haTerminado());
        partida.probarLetra('r');
        assertTrue(partida.haPerdido());
        assertTrue(partida.haTerminado());
        assertFalse(partida.haGanado());
    }
}
