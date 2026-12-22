package jkomd.dominio;

public class Configuracion {
    private String tipoEntrada;
    private String tipoSalida;
    private String nombreArchivo;
    private String plantillaHTML;
    private String DBUrl;
    private String DBUser;
    private String DBPassword;

    public Configuracion(String tipoEntrada, String tipoSalida, String nombreArchivo, String plantillaHTML, String DBUrl, String DBUser, String DBPassword) {
        this.tipoEntrada = tipoEntrada;
        this.tipoSalida = tipoSalida;
        this.nombreArchivo = nombreArchivo;
        this.plantillaHTML = plantillaHTML;
        this.DBUrl = DBUrl;
        this.DBUser = DBUser;
        this.DBPassword = DBPassword;
    }

    public String getTipoEntrada() { return tipoEntrada; }
    public String getTipoSalida() { return tipoSalida; }
    public String getNombreArchivo() { return nombreArchivo; }
    public String getPlantillaHTML() { return plantillaHTML; }
    public String getDBUrl() { return DBUrl; }
    public String getDBUser() { return DBUser; }
    public String getDBPass() { return DBPassword; }
}
