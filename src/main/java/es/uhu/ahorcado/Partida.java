package es.uhu.ahorcado;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/** Reglas de una partida. No lee ni escribe por consola. */
public class Partida {

    public static final int MAX_ERRORES = 6;

    private final String palabra;
    private final Set<Character> acertadas = new HashSet<>();
    private final List<Character> falladas = new ArrayList<>();

    public Partida(String palabra) {
        this.palabra = palabra.toLowerCase();
    }

    /**
     * Prueba una letra y devuelve true si esta en la palabra.
     * Una letra ya probada no suma un nuevo error.
     */
    public boolean probarLetra(char letra) {
        char minuscula = Character.toLowerCase(letra);
        if (palabra.indexOf(minuscula) >= 0) {
            acertadas.add(minuscula);
            return true;
        }
        if (!falladas.contains(minuscula)) {
            falladas.add(minuscula);
        }
        return false;
    }

    /** Indica si la letra ya se habia probado antes. */
    public boolean yaProbada(char letra) {
        char minuscula = Character.toLowerCase(letra);
        return acertadas.contains(minuscula) || falladas.contains(minuscula);
    }

    /** Palabra con las letras acertadas y un guion en el resto de posiciones. */
    public String getPalabraOculta() {
        StringBuilder oculta = new StringBuilder();
        for (char letra : palabra.toCharArray()) {
            if (oculta.length() > 0) {
                oculta.append(' ');
            }
            oculta.append(acertadas.contains(letra) ? letra : '_');
        }
        return oculta.toString();
    }

    public boolean haGanado() {
        for (char letra : palabra.toCharArray()) {
            if (!acertadas.contains(letra)) {
                return false;
            }
        }
        return true;
    }

    public boolean haPerdido() {
        return getErrores() >= MAX_ERRORES;
    }

    public boolean haTerminado() {
        return haGanado() || haPerdido();
    }

    public int getErrores() {
        return falladas.size();
    }

    public int getIntentosRestantes() {
        return MAX_ERRORES - getErrores();
    }

    public List<Character> getFalladas() {
        return List.copyOf(falladas);
    }

    public String getPalabra() {
        return palabra;
    }
}
