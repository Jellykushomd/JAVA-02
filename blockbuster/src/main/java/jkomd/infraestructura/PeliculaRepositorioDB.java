package jkomd.infraestructura;

import jkomd.dominio.Configuracion;
import jkomd.dominio.Pelicula;
import java.sql.*;
import java.util.List;
import java.util.ArrayList;

public class PeliculaRepositorioDB implements PeliculaRepositorio {
    private String sqlConsulta = "select codigo, titulo, genero, anio, precioAlquiler, stockDisponible, estado from pelicula";
    private String url;
    private String user;
    private String pass;

    public PeliculaRepositorioDB(Configuracion config) {
        this.url = config.getDBUrl();
        this.user = config.getDBUser();
        this.pass = config.getDBPass();
    }

    @Override
    public List<Pelicula> getAll() {
        List<Pelicula> lista = new ArrayList<>();
        try (
            Connection conn = DriverManager.getConnection(this.url, this.user, this.pass);
            Statement sql = conn.createStatement();
            ResultSet res = sql.executeQuery(sqlConsulta);
        ) {
            while (res.next()) {
                Pelicula pelicula = new Pelicula(
                    res.getString("codigo"),
                    res.getString("titulo"),
                    res.getString("genero"),
                    res.getInt("anio"),
                    res.getDouble("precioAlquiler"),
                    res.getInt("stockDisponible"),
                    res.getString("estado")
                );
                lista.add(pelicula);
            }
            return lista;
        } catch (Exception e) {
            String mensaje = "Error getAll(): al leer la base de datos";
            throw new RuntimeException(mensaje, e);
        }
    }
}
