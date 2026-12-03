package buscaminas.controlador;

import java.io.IOException;

import buscaminas.excepciones.CasillaYaDescubiertaException;
import buscaminas.modelo.Partida;
import buscaminas.persistencia.GestorPartida;
import buscaminas.vista.ConsolaVista;

public class JuegoControlador {
    private final ConsolaVista vista;
    private final GestorPartida gestor;
    private Partida partida;
    private boolean salir;

    public JuegoControlador() {
        this.vista = new ConsolaVista();
        this.gestor = new GestorPartida();
        this.partida = new Partida();
        this.salir = false;
    }

    public void iniciar() {
        vista.mostrarBienvenida();
        vista.mostrarTablero(partida);

        while (!salir && !partida.estaTerminada()) {
            String entrada = vista.leerComando();
            if (entrada == null) {
                break;
            }
            procesar(entrada.trim());
            if (!salir && !partida.estaTerminada()) {
                vista.mostrarTablero(partida);
            }
        }

        if (!salir) {
            vista.mostrarTablero(partida);
            if (partida.estaGanada()) {
                vista.mostrarMensaje("Felicidades: ha ganado la partida.");
            } else if (partida.estaPerdida()) {
                vista.mostrarMensaje("Ha pisado una mina. Fin del juego.");
            }
        }
    }

    public void procesar(String entrada) {
        if (entrada.isEmpty()) {
            vista.mostrarMensaje("Ingrese un comando.");
            return;
        }

        String comando = entrada.toUpperCase();
        if (comando.equals("S")) {
            vista.mostrarMensaje("Partida cancelada.");
            salir = true;
            return;
        }

        if (comando.equals("G")) {
            try {
                gestor.guardar(partida);
                vista.mostrarMensaje("Partida guardada.");
            } catch (IOException excepcion) {
                vista.mostrarMensaje("No se pudo guardar: " + excepcion.getMessage());
            }
            return;
        }

        if (comando.equals("C")) {
            try {
                partida = gestor.cargar();
                vista.mostrarMensaje("Partida cargada.");
                vista.mostrarTablero(partida);
            } catch (IOException | ClassNotFoundException excepcion) {
                vista.mostrarMensaje("No hay una partida guardada o no se pudo cargar.");
            }
            return;
        }

        String[] partes = entrada.trim().split("\\s+");
        if (partes.length != 2) {
            vista.mostrarMensaje("Comando invalido. Use D A5, M A5, G, C o S.");
            return;
        }

        String accion = partes[0].toUpperCase();
        String coordenada = partes[1];
        try {
            if (accion.equals("D")) {
                partida.descubrir(coordenada);
            } else if (accion.equals("M")) {
                partida.marcar(coordenada);
            } else {
                vista.mostrarMensaje("Accion invalida. Use D o M.");
            }
        } catch (IllegalArgumentException | IndexOutOfBoundsException excepcion) {
            vista.mostrarMensaje(excepcion.getMessage());
        } catch (CasillaYaDescubiertaException excepcion) {
            vista.mostrarMensaje(excepcion.getMessage());
        }
    }

    public Partida getPartida() {
        return partida;
    }
}
