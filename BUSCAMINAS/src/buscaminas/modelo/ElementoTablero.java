package buscaminas.modelo;

import java.io.Serializable;

public abstract class ElementoTablero implements Serializable {
    private static final long serialVersionUID = 1L;

    protected final int fila;
    protected final int columna;

    protected ElementoTablero(int fila, int columna) {
        this.fila = fila;
        this.columna = columna;
    }

    public int getFila() {
        return fila;
    }

    public int getColumna() {
        return columna;
    }
}
