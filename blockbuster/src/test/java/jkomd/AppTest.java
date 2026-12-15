package vic;

import vic.dominio.Pelicula;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        if (args.length != 2) {
            System.out.println("Error: Se requiere el nombre del archivo y su tipo (JSON o TXT)");
            return;
        }

        try {
            List<Pelicula> peliculas = leerPeliculas(args[0], args[1]);
            int contador = 0;

            for (Pelicula pelicula : peliculas) {
                contador++;
                System.out.println(" " + contador + " - " +
                        pelicula.getTitulo() + ": " +
                        pelicula.getGenero() + ": " +
                        pelicula.getEstado());
            }
        } catch (Exception e) {
            System.out.println("Error al leer los datos del archivo");
        }
    }

    private static List<Pelicula> leerPeliculas(String archivo, String tipo) throws Exception {
        List<Pelicula> peliculas = new ArrayList<>();

        if (tipo.equals("TXT")) {
            for (String linea : Files.readAllLines(Path.of(archivo))) {
                String[] campos = linea.split(";");
                peliculas.add(new Pelicula(campos[0], campos[1], campos[2]));
            }
        } else if (tipo.equals("JSON")) {
            String[] bloques = Files.readString(Path.of(archivo)).split("\\{");
            for (int i = 1; i < bloques.length; i++) {
                peliculas.add(new Pelicula(
                        extraerValor(bloques[i], "titulo"),
                        extraerValor(bloques[i], "genero"),
                        extraerValor(bloques[i], "estado")));
            }
        }

        return peliculas;
    }

    private static String extraerValor(String texto, String clave) {
        int inicio = texto.indexOf("\"" + clave + "\"");
        inicio = texto.indexOf(":", inicio) + 1;
        inicio = texto.indexOf("\"", inicio) + 1;
        int fin = texto.indexOf("\"", inicio);
        return texto.substring(inicio, fin);
    }
}