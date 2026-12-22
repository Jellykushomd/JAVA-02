package jkomd.aplicacion;

import jkomd.dominio.Configuracion;
import jkomd.infraestructura.PeliculaRepositorio;
import jkomd.infraestructura.PeliculaRepositorioDB;
import jkomd.infraestructura.PeliculaRepositorioJSON;
import jkomd.infraestructura.PeliculaRepositorioTXT;

public class PeliculaRepositorioFactory {
    public static PeliculaRepositorio get(Configuracion config) {
        switch (config.getTipoEntrada()) {
            case "TXT" -> {
                return new PeliculaRepositorioTXT(config.getNombreArchivo());
            }
            case "JSON" -> {
                return new PeliculaRepositorioJSON(config.getNombreArchivo());
            }
            case "DB" -> {
                return new PeliculaRepositorioDB(config);
            }
            default -> {
                throw new RuntimeException("El tipo de archivo no está contemplado");
            }
        }
    }
}
