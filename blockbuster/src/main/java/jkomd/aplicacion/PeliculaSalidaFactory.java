package jkomd.aplicacion;

import jkomd.presentacion.PeliculaSalida;
import jkomd.presentacion.PeliculaConsola;
import jkomd.presentacion.PeliculaHTML;
import jkomd.presentacion.PeliculaVentana;
import jkomd.dominio.Configuracion;
import jkomd.infraestructura.PeliculaRepositorio;

public class PeliculaSalidaFactory {
    public static PeliculaSalida get(Configuracion config, PeliculaRepositorio repo) {
        switch (config.getTipoSalida()) {
            case "Consola" -> { return new PeliculaConsola(); }
            case "HTML" -> { return new PeliculaHTML(); }
            case "Ventana" -> { return new PeliculaVentana(repo, "Listado de Películas", 1000, 600); }
            default -> { throw new RuntimeException("Error al crear clase de PeliculaSalida"); }
        }
    }
}
