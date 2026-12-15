package jkomd;

import java.util.List;
import jkomd.aplicacion.ConfiguracionFactory;
import jkomd.aplicacion.PeliculaRepositorioFactory;
import jkomd.dominio.Configuracion;
import jkomd.dominio.Pelicula;
import jkomd.infraestructura.PeliculaRepositorio;
import jkomd.presentacion.PeliculaConsola;
import jkomd.presentacion.PeliculaHTML;
import jkomd.presentacion.PeliculaSalida;

public class App {
    public static void main(String[] args) throws Exception {
        Configuracion config = ConfiguracionFactory.get();

        PeliculaRepositorio repo = PeliculaRepositorioFactory.get(
            config.getTipoArchivo(),
            config.getNombreArchivo()
        );

        List<Pelicula> lista = repo.getAll();

        PeliculaSalida salida;
        if (config.getTipoSalida().equals("HTML")) {
            salida = new PeliculaHTML();
        } else {
            salida = new PeliculaConsola();
        }

        salida.show(lista);
    }
}
