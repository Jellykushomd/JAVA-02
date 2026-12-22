package jkomd.presentacion;

import java.util.List;
import javax.swing.table.DefaultTableModel;
import jkomd.dominio.Pelicula;

public class PeliculaTabla {
    // Atributos
    private DefaultTableModel modelo;

    // Constructores
    public PeliculaTabla(List<Pelicula> lista) {
        // Configurar la tabla
        String[] columnas = {"N.°", "Código", "Título", "Género", "Año", "Precio Alquiler", "Stock", "Estado"};
        modelo = new DefaultTableModel(columnas, 0) {
            @Override
            public boolean isCellEditable(int fila, int columna) {
                return false;
            }
        };

        int contador = 0;
        for (Pelicula pelicula : lista) {
            contador++;
            Object[] fila = {
                contador,
                pelicula.getCodigo(),
                pelicula.getTitulo(),
                pelicula.getGenero(),
                pelicula.getAnio(),
                "$" + pelicula.getPrecioAlquiler(),
                pelicula.getStockDisponible(),
                pelicula.getEstado()
            };
            modelo.addRow(fila);
        }
    }

    // Métodos
    public DefaultTableModel getModelo() {
        return modelo;
    }
}
