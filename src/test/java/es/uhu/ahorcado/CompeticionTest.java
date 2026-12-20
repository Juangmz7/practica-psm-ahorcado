package es.uhu.ahorcado;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CompeticionTest {

    private static Partida ganada() {
        Partida partida = new Partida("oso");
        partida.probarLetra('o');
        partida.probarLetra('s');
        return partida;
    }

    private static Partida perdida() {
        Partida partida = new Partida("oso");
        for (char letra : "abcdef".toCharArray()) {
            partida.probarLetra(letra);
        }
        return partida;
    }

    @Test
    void enLaPrimeraPartidaProponeElJugador1() {
        Competicion competicion = new Competicion("Ana", "Luis");
        assertEquals("Ana", competicion.getProponente());
        assertEquals("Luis", competicion.getAdivinador());
    }

    @Test
    void losRolesSeAlternanEnCadaPartida() {
        Competicion competicion = new Competicion("Ana", "Luis");
        competicion.registrarPartida(ganada());
        assertEquals("Luis", competicion.getProponente());
        assertEquals("Ana", competicion.getAdivinador());
        competicion.registrarPartida(ganada());
        assertEquals("Ana", competicion.getProponente());
    }

    @Test
    void siElAdivinadorAciertaElPuntoEsSuyo() {
        Competicion competicion = new Competicion("Ana", "Luis");
        competicion.registrarPartida(ganada());
        assertEquals(1, competicion.getVictorias("Luis"));
        assertEquals(0, competicion.getVictorias("Ana"));
    }

    @Test
    void siElAdivinadorPierdeElPuntoEsDeQuienPropuso() {
        Competicion competicion = new Competicion("Ana", "Luis");
        competicion.registrarPartida(perdida());
        assertEquals(1, competicion.getVictorias("Ana"));
        assertEquals(0, competicion.getVictorias("Luis"));
    }

    @Test
    void terminaCuandoUnJugadorLlegaATresVictorias() {
        Competicion competicion = new Competicion("Ana", "Luis");
        competicion.registrarPartida(ganada());   // Luis 1
        competicion.registrarPartida(perdida());  // Luis 2 (propuso Luis)
        assertFalse(competicion.haTerminado());
        competicion.registrarPartida(ganada());   // Luis 3
        assertTrue(competicion.haTerminado());
        assertEquals("Luis", competicion.getGanador());
        assertEquals(3, competicion.getPartidasJugadas());
    }

    @Test
    void conDosADosNoTerminaYGanaQuienLlegaATres() {
        Competicion competicion = new Competicion("Ana", "Luis");
        competicion.registrarPartida(ganada());   // Luis 1
        competicion.registrarPartida(ganada());   // Ana 1
        competicion.registrarPartida(perdida());  // Ana 2
        competicion.registrarPartida(perdida());  // Luis 2
        assertFalse(competicion.haTerminado());
        assertNull(competicion.getGanador());
        assertEquals("Ana 2 - 2 Luis", competicion.getMarcador());
        competicion.registrarPartida(perdida());  // Ana 3
        assertTrue(competicion.haTerminado());
        assertEquals("Ana", competicion.getGanador());
        assertEquals(5, competicion.getPartidasJugadas());
    }
}
