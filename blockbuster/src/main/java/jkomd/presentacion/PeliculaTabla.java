package jkomd.presentacion;

import java.util.List;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
import jkomd.dominio.Pelicula;

public class PeliculaTabla {
    private List<Pelicula> lista;
    private DefaultTableModel modelo;
    private JTable tabla;
    private JScrollPane panel;

    public PeliculaTabla(List<Pelicula> lista) {
        this.lista = lista;
        String[] columnas = {"N.°", "Código", "Título", "Género", "Año", "Precio Alquiler", "Stock", "Estado"};
        this.modelo = new DefaultTableModel(columnas, 0) {
            @Override
            public boolean isCellEditable(int fila, int columna) {
                return false;
            }
        };

        int contador = 0;
        for (Pelicula p : lista) {
            contador++;
            Object[] fila = {
                contador,
                p.getCodigo(),
                p.getTitulo(),
                p.getGenero(),
                p.getAnio(),
                p.getPrecioAlquiler(),
                p.getStockDisponible(),
                p.getEstado()
            };
            this.modelo.addRow(fila);
        }

        this.tabla = new JTable(this.modelo);
        this.panel = new JScrollPane(this.tabla);
    }

    public DefaultTableModel getModelo() { return modelo; }
    public JTable getTabla() { return tabla; }
    public JScrollPane getPanel() { return panel; }

    public Pelicula getPeliculaSeleccionada() {
        int fila = this.tabla.getSelectedRow();
        if (fila >= 0 && fila < this.lista.size()) {
            return this.lista.get(fila);
        }
        return null;
    }
}
