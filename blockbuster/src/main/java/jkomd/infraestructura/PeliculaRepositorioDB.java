package jkomd.infraestructura;

import jkomd.dominio.Configuracion;
import jkomd.dominio.Pelicula;
import java.util.List;
import java.util.ArrayList;
import java.sql.*;

public class PeliculaRepositorioDB implements PeliculaRepositorio {
    // Atributos
    private String DB_Database;
    private String DB_User;
    private String DB_Password;

    private String sqlConsulta = "select codigo, titulo, genero, anio, precioAlquiler, stockDisponible, estado from pelicula;";
    private String sqlConsultaPorCodigo = "select 1 from pelicula where codigo = ? ";
    private String sqlInsert = "insert into pelicula values (?,?,?,?,?,?,?);";
    private String sqlDelete = "delete from pelicula where codigo = ? ;";
    private String sqlUpdate = "update pelicula " +
                               " set titulo = ? , genero = ?, anio = ? , precioAlquiler = ?, stockDisponible = ?, estado = ? " +
                               " where codigo = ?;";

    // Constructores
    public PeliculaRepositorioDB(Configuracion config) {
        this.DB_Database = config.getDBUrl();
        this.DB_User = config.getDBUser();
        this.DB_Password = config.getDBPass();
    }

    // Métodos
    @Override
    public List<Pelicula> getAll() {
        List<Pelicula> lista = new ArrayList<>();
        try {
            Connection conn = DriverManager.getConnection(DB_Database, DB_User, DB_Password);
            Statement stm = conn.createStatement();
            ResultSet res = stm.executeQuery(this.sqlConsulta);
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
        } catch (Exception e) {
            String mensaje = "Error al consultar la base de datos";
            throw new RuntimeException(mensaje, e);
        }
        return lista;
    }

    // Consultar si existe una película en la DB
    @Override
    public boolean existe(String codigo) {
        try {
            Connection conn = DriverManager.getConnection(DB_Database, DB_User, DB_Password);
            PreparedStatement stm = conn.prepareStatement(sqlConsultaPorCodigo);
            stm.setString(1, codigo);
            ResultSet res = stm.executeQuery();
            return res.next();
        } catch (Exception e) {
            String mensaje = "Error al verificar si existe una película en la DB";
            throw new RuntimeException(mensaje, e);
        }
    }

    // Grabar una película en la base de datos
    @Override
    public boolean grabar(Pelicula pelicula) {
        // Validar si el código es repetido
        if (existe(pelicula.getCodigo())) {
            throw new RuntimeException("El código de la película ya existe en la base de datos");
        }
        // Insertar la nueva película
        try {
            Connection conn = DriverManager.getConnection(DB_Database, DB_User, DB_Password);
            PreparedStatement stm = conn.prepareStatement(sqlInsert);
            // Colocar los datos de película en el statement
            stm.setString(1, pelicula.getCodigo());
            stm.setString(2, pelicula.getTitulo());
            stm.setString(3, pelicula.getGenero());
            stm.setInt(4, pelicula.getAnio());
            stm.setDouble(5, pelicula.getPrecioAlquiler());
            stm.setInt(6, pelicula.getStockDisponible());
            stm.setString(7, pelicula.getEstado());

            int noFilas = stm.executeUpdate();
            return noFilas > 0;
        } catch (Exception e) {
            String mensaje = "Error al grabar una nueva película en la DB";
            throw new RuntimeException(mensaje, e);
        }
    }
}
