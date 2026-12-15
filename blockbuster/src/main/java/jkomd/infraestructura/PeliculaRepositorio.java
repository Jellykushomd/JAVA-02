package jkomd.infraestructura;

import jkomd.dominio.Pelicula;
import java.util.List;

public interface PeliculaRepositorio {
    List<Pelicula> getAll();
}
