package jkomd.infraestructura;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import jkomd.dominio.Pelicula;

import java.lang.reflect.Type;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class PeliculaRepositorioJSON implements PeliculaRepositorio {
    private String nombreArchivo;

    public PeliculaRepositorioJSON(String nombreArchivo) {
        this.nombreArchivo = nombreArchivo;
    }

    @Override
    public List<Pelicula> getAll() {
        List<Pelicula> lista = new ArrayList<>();
        try {
            String contenido = Files.readString(Path.of(nombreArchivo));
            Gson gson = new Gson();
            Type tipoLista = new TypeToken<List<Pelicula>>(){}.getType();
            lista = gson.fromJson(contenido, tipoLista);
        } catch (Exception e) {
            System.out.println("Error al leer el archivo JSON: " + e.getMessage());
        }
        return lista;
    }
}
