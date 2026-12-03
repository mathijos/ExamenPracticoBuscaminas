package buscaminas.persistencia;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

import buscaminas.modelo.Partida;

public class GestorPartida {
    private static final String RUTA_ARCHIVO = "buscaminas_guardado.dat";

    public void guardar(Partida partida) throws IOException {
        try (ObjectOutputStream salida = new ObjectOutputStream(
                new FileOutputStream(new File(RUTA_ARCHIVO)))) {
            salida.writeObject(partida);
        }
    }

    public Partida cargar() throws IOException, ClassNotFoundException {
        try (ObjectInputStream entrada = new ObjectInputStream(
                new FileInputStream(new File(RUTA_ARCHIVO)))) {
            Object objeto = entrada.readObject();
            if (!(objeto instanceof Partida)) {
                throw new IOException("El archivo no contiene una partida valida.");
            }
            return (Partida) objeto;
        }
    }

    public boolean existePartidaGuardada() {
        return new File(RUTA_ARCHIVO).isFile();
    }
}
