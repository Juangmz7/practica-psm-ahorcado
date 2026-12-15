package es.uhu.ahorcado;

/** Dibujo del ahorcado, que avanza un paso con cada error. */
public class DibujoAhorcado {

    public String dibujar(int errores) {
        String cabeza = errores >= 1 ? "O" : " ";
        String cuerpo = errores >= 2 ? "|" : " ";
        String brazoIzquierdo = errores >= 3 ? "/" : " ";
        String brazoDerecho = errores >= 4 ? "\\" : " ";
        String piernaIzquierda = errores >= 5 ? "/" : " ";
        String piernaDerecha = errores >= 6 ? "\\" : " ";
        return String.join("\n",
                "  +---+",
                "  |   |",
                "  |   " + cabeza,
                "  |  " + brazoIzquierdo + cuerpo + brazoDerecho,
                "  |  " + piernaIzquierda + " " + piernaDerecha,
                "  |",
                "=======");
    }
}
