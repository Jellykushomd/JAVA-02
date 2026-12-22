package jkomd.aplicacion;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import jkomd.dominio.Configuracion;
import java.nio.file.Files;
import java.nio.file.Path;

public class ConfiguracionFactory {
    public static Configuracion get() throws Exception {
        String contenido = Files.readString(Path.of("config.json"));
        JsonObject campos = JsonParser.parseString(contenido).getAsJsonObject();

        return new Configuracion(
            campos.get("tipoEntrada").getAsString(),
            campos.get("tipoSalida").getAsString(),
            campos.get("nombreArchivo").getAsString(),
            campos.get("plantillaHTML").getAsString(),
            campos.get("DBUrl").getAsString(),
            campos.get("DBUser").getAsString(),
            campos.get("DBPassword").getAsString()
        );
    }
}
