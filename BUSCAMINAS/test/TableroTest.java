package test;

import java.util.Random;

import buscaminas.modelo.Casilla;
import buscaminas.modelo.Tablero;

public class TableroTest {
    public static void main(String[] args) {
        Tablero tablero = new Tablero(new Random(1L));

        if (tablero.getTamano() != 10) {
            throw new AssertionError("El tablero debe ser de 10x10.");
        }

        int cantidadMinas = 0;
        for (int fila = 0; fila < Tablero.TAMANO; fila++) {
            for (int columna = 0; columna < Tablero.TAMANO; columna++) {
                Casilla casilla = tablero.getCasilla(fila, columna);
                if (casilla.isMina()) {
                    cantidadMinas++;
                }
            }
        }
        if (cantidadMinas != 10) {
            throw new AssertionError("Debe haber 10 minas.");
        }

        Casilla casillaSegura = null;
        for (int fila = 0; fila < Tablero.TAMANO && casillaSegura == null; fila++) {
            for (int columna = 0; columna < Tablero.TAMANO; columna++) {
                Casilla casilla = tablero.getCasilla(fila, columna);
                if (!casilla.isMina()) {
                    casillaSegura = casilla;
                    break;
                }
            }
        }

        try {
            tablero.descubrir(casillaSegura.getFila(), casillaSegura.getColumna());
            if (!casillaSegura.isDescubierta()) {
                throw new AssertionError("La casilla segura debe quedar descubierta.");
            }
        } catch (Exception excepcion) {
            throw new AssertionError(excepcion);
        }

        System.out.println("Pruebas basicas completadas.");
    }
}
