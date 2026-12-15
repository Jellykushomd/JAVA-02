package jkomd.presentacion;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import jkomd.dominio.Pelicula;

public class PeliculaHTML implements PeliculaSalida {

    @Override
    public void show(List<Pelicula> lista) {
        try {
            String tabla = "<table>";
            tabla += "<tr><th>N.°</th><th>Código</th><th>Título</th><th>Género</th><th>Año</th><th>Precio Alquiler</th><th>Stock</th><th>Estado</th></tr>";

            int contador = 0;
            for (Pelicula pelicula : lista) {
                contador++;
                String fila = "<tr>";
                fila += "<td>" + contador + "</td>";
                fila += "<td>" + pelicula.getCodigo() + "</td>";
                fila += "<td>" + pelicula.getTitulo() + "</td>";
                fila += "<td>" + pelicula.getGenero() + "</td>";
                fila += "<td>" + pelicula.getAnio() + "</td>";
                fila += "<td>$" + pelicula.getPrecioAlquiler() + "</td>";
                fila += "<td>" + pelicula.getStockDisponible() + "</td>";
                fila += "<td>" + pelicula.getEstado() + "</td>";
                fila += "</tr>";
                tabla += fila;
            }
            tabla += "</table>";

            String plantilla = Files.readString(Path.of("plantillaHTML.txt"));
            plantilla = plantilla.replace("</ListaPeliculas>", tabla);
            Files.writeString(Path.of("salida.html"), plantilla);

            System.out.println("Archivo salida.html generado");
        } catch (Exception e) {
            System.out.println("Error al generar el archivo HTML: " + e.getMessage());
        }
    }
}
