package buscaminas.modelo;

import buscaminas.excepciones.CasillaYaDescubiertaException;

public class Casilla extends ElementoTablero {
    private static final long serialVersionUID = 1L;

    private boolean mina;
    private boolean descubierta;
    private boolean marcada;
    private int minasAlrededor;

    public Casilla(int fila, int columna) {
        super(fila, columna);
    }

    public boolean isMina() {
        return mina;
    }

    public void setMina(boolean mina) {
        this.mina = mina;
    }

    public boolean isDescubierta() {
        return descubierta;
    }

    public boolean isMarcada() {
        return marcada;
    }

    public void marcar() {
        if (!descubierta) {
            marcada = !marcada;
        }
    }

    public void setMarcada(boolean marcada) {
        this.marcada = marcada && !descubierta;
    }

    public void descubrir() throws CasillaYaDescubiertaException {
        if (descubierta) {
            throw new CasillaYaDescubiertaException(
                    "La casilla " + (char) ('A' + fila) + (columna + 1) + " ya esta descubierta.");
        }
        if (marcada) {
            throw new CasillaYaDescubiertaException("No puede descubrir una casilla marcada.");
        }
        descubierta = true;
    }

    public int getMinasAlrededor() {
        return minasAlrededor;
    }

    public void setMinasAlrededor(int minasAlrededor) {
        this.minasAlrededor = minasAlrededor;
    }
}
