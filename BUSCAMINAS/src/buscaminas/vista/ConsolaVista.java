package buscaminas.vista;

import java.util.Scanner;
import java.util.NoSuchElementException;

import buscaminas.modelo.Casilla;
import buscaminas.modelo.Partida;
import buscaminas.modelo.Tablero;

public class ConsolaVista {
    private final Scanner scanner = new Scanner(System.in);

    public void mostrarBienvenida() {
        System.out.println("=================================");
        System.out.println("      BUSCAMINAS 10 x 10");
        System.out.println("=================================");
        System.out.println("D A1 = descubrir  |  M A1 = marcar");
        System.out.println("G = guardar       |  C = cargar");
        System.out.println("S = salir");
    }

    public void mostrarTablero(Partida partida) {
        Tablero tablero = partida.getTablero();
        System.out.print("   ");
        for (int columna = 1; columna <= Tablero.TAMANO; columna++) {
            System.out.printf("%-3d", columna);
        }
        System.out.println();

        for (int fila = 0; fila < Tablero.TAMANO; fila++) {
            System.out.printf("%c  ", (char) ('A' + fila));
            for (int columna = 0; columna < Tablero.TAMANO; columna++) {
                Casilla casilla = tablero.getCasilla(fila, columna);
                String simbolo;
                if (casilla.isDescubierta() && casilla.isMina()) {
                    simbolo = "X";
                } else if (partida.estaPerdida() && casilla.isMina()) {
                    simbolo = "X";
                } else if (casilla.isMarcada()) {
                    simbolo = "*";
                } else if (!casilla.isDescubierta()) {
                    simbolo = ".";
                } else if (casilla.getMinasAlrededor() == 0) {
                    simbolo = "V";
                } else {
                    simbolo = String.valueOf(casilla.getMinasAlrededor());
                }
                System.out.printf("%-3s", simbolo);
            }
            System.out.println();
        }
        System.out.println("Minas restantes: " + tablero.getMinasRestantes());
    }

    public void mostrarMensaje(String mensaje) {
        System.out.println(mensaje);
    }

    public String leerComando() {
        System.out.print("> ");
        try {
            return scanner.nextLine();
        } catch (NoSuchElementException excepcion) {
            return null;
        }
    }
}
