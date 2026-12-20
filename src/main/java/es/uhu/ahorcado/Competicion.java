package es.uhu.ahorcado;

/**
 * Competicion entre dos jugadores al mejor de cinco partidas.
 * En cada partida uno propone la palabra y el otro la adivina; los roles se alternan.
 * No lee ni escribe por consola.
 */
public class Competicion {

    public static final int PARTIDAS = 5;
    public static final int VICTORIAS_PARA_GANAR = PARTIDAS / 2 + 1;

    private final String[] jugadores;
    private final int[] victorias = new int[2];
    private int partidasJugadas;

    public Competicion(String jugador1, String jugador2) {
        this.jugadores = new String[] {jugador1, jugador2};
    }

    /** Jugador que propone la palabra en la partida actual. */
    public String getProponente() {
        return jugadores[indiceProponente()];
    }

    /** Jugador que adivina la palabra en la partida actual. */
    public String getAdivinador() {
        return jugadores[1 - indiceProponente()];
    }

    /** Suma el punto de la partida: al adivinador si gano, si no a quien propuso. */
    public void registrarPartida(Partida partida) {
        int ganador = partida.haGanado() ? 1 - indiceProponente() : indiceProponente();
        victorias[ganador]++;
        partidasJugadas++;
    }

    public boolean haTerminado() {
        return victorias[0] >= VICTORIAS_PARA_GANAR || victorias[1] >= VICTORIAS_PARA_GANAR;
    }

    /** Ganador de la competicion, o null si aun no ha terminado. */
    public String getGanador() {
        if (!haTerminado()) {
            return null;
        }
        return victorias[0] > victorias[1] ? jugadores[0] : jugadores[1];
    }

    public int getVictorias(String jugador) {
        return jugador.equals(jugadores[0]) ? victorias[0] : victorias[1];
    }

    public int getPartidasJugadas() {
        return partidasJugadas;
    }

    public String getMarcador() {
        return jugadores[0] + " " + victorias[0] + " - " + victorias[1] + " " + jugadores[1];
    }

    private int indiceProponente() {
        return partidasJugadas % 2;
    }
}
