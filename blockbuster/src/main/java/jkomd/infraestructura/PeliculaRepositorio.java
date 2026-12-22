package jkomd.infraestructura;

import java.util.List;
import jkomd.dominio.Pelicula;

public interface PeliculaRepositorio {
    List<Pelicula> getAll();
    default boolean existe(String codigo) { return false; }
    default boolean grabar(Pelicula pelicula) { return false; }
}
