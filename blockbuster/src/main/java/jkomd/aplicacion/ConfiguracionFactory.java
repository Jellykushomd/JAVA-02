package jkomd.aplicacion;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import jkomd.dominio.Configuracion;

import java.nio.file.Files;
import java.nio.file.Path;

public class ConfiguracionFactory {
    public static Configuracion get() throws Exception {
        String contenido = Files.readString(Path.of("config.json"));
        JsonArray datos = JsonParser.parseString(contenido).getAsJsonArray();
        for (JsonElement elemento : datos) {
            JsonObject campos = elemento.getAsJsonObject();
            return new Configuracion(
                campos.get("tipoArchivo").getAsString(),
                campos.get("nombreArchivo").getAsString(),
                campos.get("tipoSalida").getAsString(),
                campos.get("nombreArchivoHTML").getAsString(),
                campos.get("nombrePlantillaHTML").getAsString()
            );
        }
        throw new RuntimeException("No se encontró configuración en config.json");
    }
}
