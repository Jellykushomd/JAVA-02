package jkomd.aplicacion;

import jkomd.infraestructura.PeliculaRepositorio;
import jkomd.infraestructura.PeliculaRepositorioJSON;
import jkomd.infraestructura.PeliculaRepositorioTXT;

public class PeliculaRepositorioFactory {
    public static PeliculaRepositorio get(String tipoArchivo, String nombreArchivo) {
        switch (tipoArchivo) {
            case "TXT" -> { return new PeliculaRepositorioTXT(nombreArchivo); }
            case "JSON" -> { return new PeliculaRepositorioJSON(nombreArchivo); }
            default -> { throw new RuntimeException("Error al crear el repositorio"); }
        }
    }
}
