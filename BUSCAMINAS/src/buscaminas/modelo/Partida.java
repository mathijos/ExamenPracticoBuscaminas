package buscaminas.modelo;

import java.io.Serializable;

import buscaminas.excepciones.CasillaYaDescubiertaException;

public class Partida implements Serializable {
    private static final long serialVersionUID = 1L;

    private final Tablero tablero;
    private boolean perdida;

    public Partida() {
        this.tablero = new Tablero();
    }

    public boolean descubrir(int fila, int columna) throws CasillaYaDescubiertaException {
        boolean segura = tablero.descubrir(fila, columna);
        if (!segura) {
            perdida = true;
        }
        return segura;
    }

    public boolean descubrir(String coordenada) throws CasillaYaDescubiertaException {
        int[] posicion = tablero.convertirCoordenada(coordenada);
        return descubrir(posicion[0], posicion[1]);
    }

    public void marcar(String coordenada) {
        tablero.marcar(coordenada);
    }

    public boolean estaTerminada() {
        return perdida || tablero.estaGanado();
    }

    public boolean estaGanada() {
        return tablero.estaGanado();
    }

    public boolean estaPerdida() {
        return perdida;
    }

    public Tablero getTablero() {
        return tablero;
    }
}
