package buscaminas.modelo;

import java.io.Serializable;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Random;

import buscaminas.excepciones.CasillaYaDescubiertaException;

public class Tablero implements Serializable {
    private static final long serialVersionUID = 1L;
    public static final int TAMANO = 10;
    public static final int CANTIDAD_MINAS = 10;

    private final Casilla[][] casillas;
    private final Random random;
    private int minasRestantes;

    public Tablero() {
        this(new Random());
    }

    public Tablero(Random random) {
        this.casillas = new Casilla[TAMANO][TAMANO];
        this.random = random;
        this.minasRestantes = CANTIDAD_MINAS;

        for (int fila = 0; fila < TAMANO; fila++) {
            for (int columna = 0; columna < TAMANO; columna++) {
                casillas[fila][columna] = new Casilla(fila, columna);
            }
        }
        colocarMinas();
        calcularNumeros();
    }

    private void colocarMinas() {
        int colocadas = 0;
        while (colocadas < CANTIDAD_MINAS) {
            int fila = random.nextInt(TAMANO);
            int columna = random.nextInt(TAMANO);
            Casilla casilla = casillas[fila][columna];
            if (!casilla.isMina()) {
                casilla.setMina(true);
                colocadas++;
            }
        }
    }

    private void calcularNumeros() {
        for (int fila = 0; fila < TAMANO; fila++) {
            for (int columna = 0; columna < TAMANO; columna++) {
                Casilla casilla = casillas[fila][columna];
                casilla.setMinasAlrededor(contarMinas(fila, columna));
            }
        }
    }

    private int contarMinas(int fila, int columna) {
        int total = 0;
        for (int df = -1; df <= 1; df++) {
            for (int dc = -1; dc <= 1; dc++) {
                if (df == 0 && dc == 0) {
                    continue;
                }
                int f = fila + df;
                int c = columna + dc;
                if (esValida(f, c) && casillas[f][c].isMina()) {
                    total++;
                }
            }
        }
        return total;
    }

    public Casilla getCasilla(int fila, int columna) {
        validarCoordenadas(fila, columna);
        return casillas[fila][columna];
    }

    public Casilla getCasilla(String coordenada) {
        int[] posicion = convertirCoordenada(coordenada);
        return getCasilla(posicion[0], posicion[1]);
    }

    public boolean descubrir(int fila, int columna) throws CasillaYaDescubiertaException {
        validarCoordenadas(fila, columna);
        Casilla inicial = casillas[fila][columna];
        inicial.descubrir();

        if (inicial.isMina()) {
            return false;
        }

        if (inicial.getMinasAlrededor() == 0) {
            revelarVacios(fila, columna);
        }
        return true;
    }

    public boolean descubrirCasilla(int fila, int columna) throws CasillaYaDescubiertaException {
        return descubrir(fila, columna);
    }

    public boolean descubrir(String coordenada) throws CasillaYaDescubiertaException {
        int[] posicion = convertirCoordenada(coordenada);
        return descubrir(posicion[0], posicion[1]);
    }

    private void revelarVacios(int filaInicial, int columnaInicial) {
        Deque<int[]> pendientes = new ArrayDeque<>();
        pendientes.add(new int[] { filaInicial, columnaInicial });

        while (!pendientes.isEmpty()) {
            int[] posicion = pendientes.removeFirst();
            int fila = posicion[0];
            int columna = posicion[1];

            for (int df = -1; df <= 1; df++) {
                for (int dc = -1; dc <= 1; dc++) {
                    int f = fila + df;
                    int c = columna + dc;
                    if (!esValida(f, c)) {
                        continue;
                    }
                    Casilla casilla = casillas[f][c];
                    if (casilla.isDescubierta() || casilla.isMarcada() || casilla.isMina()) {
                        continue;
                    }
                    try {
                        casilla.descubrir();
                    } catch (CasillaYaDescubiertaException excepcion) {
                        continue;
                    }
                    if (casilla.getMinasAlrededor() == 0) {
                        pendientes.add(new int[] { f, c });
                    }
                }
            }
        }
    }

    public void marcar(int fila, int columna) {
        validarCoordenadas(fila, columna);
        Casilla casilla = casillas[fila][columna];
        casilla.marcar();
        minasRestantes = CANTIDAD_MINAS - contarMarcadas();
    }

    public void marcarCasilla(int fila, int columna) {
        marcar(fila, columna);
    }

    public void marcar(String coordenada) {
        int[] posicion = convertirCoordenada(coordenada);
        marcar(posicion[0], posicion[1]);
    }

    private int contarMarcadas() {
        int total = 0;
        for (Casilla[] fila : casillas) {
            for (Casilla casilla : fila) {
                if (casilla.isMarcada()) {
                    total++;
                }
            }
        }
        return total;
    }

    public boolean estaGanado() {
        for (Casilla[] fila : casillas) {
            for (Casilla casilla : fila) {
                if (!casilla.isMina() && !casilla.isDescubierta()) {
                    return false;
                }
            }
        }
        return true;
    }

    public int getMinasRestantes() {
        return minasRestantes;
    }

    public int getTamano() {
        return TAMANO;
    }

    public int contarCasillasDescubiertas() {
        int total = 0;
        for (Casilla[] fila : casillas) {
            for (Casilla casilla : fila) {
                if (casilla.isDescubierta()) {
                    total++;
                }
            }
        }
        return total;
    }

    public int[] convertirCoordenada(String texto) {
        if (texto == null) {
            throw new IllegalArgumentException("Debe ingresar una coordenada.");
        }
        String coordenada = texto.trim().toUpperCase();
        if (coordenada.length() < 2) {
            throw new IllegalArgumentException("Formato invalido. Ejemplo: A5");
        }

        char letra = coordenada.charAt(0);
        if (letra < 'A' || letra >= 'A' + TAMANO) {
            throw new IllegalArgumentException("La letra debe estar entre A y " + (char) ('A' + TAMANO - 1) + ".");
        }

        int columna;
        try {
            columna = Integer.parseInt(coordenada.substring(1)) - 1;
        } catch (NumberFormatException excepcion) {
            throw new IllegalArgumentException("Formato invalido. Ejemplo: A5");
        }
        if (columna < 0 || columna >= TAMANO) {
            throw new IllegalArgumentException("El numero debe estar entre 1 y " + TAMANO + ".");
        }
        return new int[] { letra - 'A', columna };
    }

    private void validarCoordenadas(int fila, int columna) {
        if (!esValida(fila, columna)) {
            throw new IndexOutOfBoundsException("La casilla esta fuera del tablero.");
        }
    }

    private boolean esValida(int fila, int columna) {
        return fila >= 0 && fila < TAMANO && columna >= 0 && columna < TAMANO;
    }
}
