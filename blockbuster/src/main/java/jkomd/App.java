package jkomd;

import java.util.List;
import jkomd.aplicacion.ConfiguracionFactory;
import jkomd.aplicacion.PeliculaRepositorioFactory;
import jkomd.aplicacion.PeliculaSalidaFactory;
import jkomd.dominio.Configuracion;
import jkomd.dominio.Pelicula;
import jkomd.infraestructura.PeliculaRepositorio;
import jkomd.presentacion.PeliculaSalida;

public class App {
    public static void main(String[] args) throws Exception {
        Configuracion config = ConfiguracionFactory.get();
        PeliculaRepositorio repo = PeliculaRepositorioFactory.get(config);
        List<Pelicula> lista = repo.getAll();
        PeliculaSalida salida = PeliculaSalidaFactory.get(config, repo);
        salida.show(lista);
    }
}
