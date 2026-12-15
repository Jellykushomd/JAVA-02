package jkomd.presentacion;

import jkomd.dominio.Pelicula;
import java.util.List;

public class PeliculaConsola implements PeliculaSalida {
    @Override
    public void show(List<Pelicula> lista) {
        int contador = 0;
        for (Pelicula pelicula : lista) {
            contador++;
            System.out.println(" " + contador + ": " +
                pelicula.getCodigo() + ": " +
                pelicula.getTitulo() + " (" +
                pelicula.getAnio() + ") - " +
                pelicula.getGenero() + " | $" +
                pelicula.getPrecioAlquiler() + " | Stock: " +
                pelicula.getStockDisponible() + " [" +
                pelicula.getEstado() + "]");
        }
    }
}
