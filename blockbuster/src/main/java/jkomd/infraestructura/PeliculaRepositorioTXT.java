package jkomd.infraestructura;

import jkomd.dominio.Pelicula;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class PeliculaRepositorioTXT implements PeliculaRepositorio {
    private String nombreArchivo;

    public PeliculaRepositorioTXT(String nombreArchivo) {
        this.nombreArchivo = nombreArchivo;
    }

    @Override
    public List<Pelicula> getAll() {
        List<Pelicula> lista = new ArrayList<>();
        try {
            List<String> lineas = Files.readAllLines(Path.of(nombreArchivo));
            for (String linea : lineas) {
                if (linea.trim().isEmpty()) continue;
                String[] campos = linea.split(";");
                Pelicula p = new Pelicula(
                    campos[0].trim(),
                    campos[1].trim(),
                    campos[2].trim(),
                    Integer.parseInt(campos[3].trim()),
                    Double.parseDouble(campos[4].trim()),
                    Integer.parseInt(campos[5].trim()),
                    campos[6].trim()
                );
                lista.add(p);
            }
        } catch (Exception e) {
            System.out.println("Error al leer el archivo TXT: " + e.getMessage());
        }
        return lista;
    }
}
