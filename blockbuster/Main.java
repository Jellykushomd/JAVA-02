import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        try {
            if (args.length != 2) {
                System.out.println("Error: se requiere el nombre del archivo y su tipo");
                return;
            }

            String nombreArchivo = args[0];
            String tipoArchivo = args[1].toUpperCase();

            // CASO 1: ARCHIVO TXT
            if (tipoArchivo.equals("TXT")) {
                List<String> datos = Files.readAllLines(Path.of(nombreArchivo));
                int contador = 0;

                for (String linea : datos) {
                    contador++;

                    String[] campos = linea.split(";");

                    String codigo = campos[0];
                    String nombre = campos[1];
                    String laboratorio = campos[2];

                    Medicina medicina = new Medicina(codigo, nombre, laboratorio);

                    System.out.println(" " + contador + " - " +
                            medicina.getCodigo() + ": " +
                            medicina.getNombre() + " " +
                            medicina.getLaboratorio());
                }
            } else if (tipoArchivo.equals("JSON")) { // Caso 2: archivo JSON
                String contenido = Files.readString(Path.of(nombreArchivo));
                JsonArray datos = JsonParser.parseString(contenido).getAsJsonArray();

                for (JsonElement fila : datos) {
                    JsonObject campos = fila.getAsJsonObject();
                    System.out.println(" - " + campos.get("codigo").getAsString());
                }

                System.out.println("Pendiente de implementacion.");
            } else {
                System.out.println("Tipo de archivo no soportado: " + args[1]);
            }
        } catch (Exception e) {
            System.out.println("Error al leer los datos del archivo: " + e.getMessage());
        }
    }
}