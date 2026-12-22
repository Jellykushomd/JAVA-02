package jkomd.presentacion;

import java.util.List;
import javax.swing.JFrame;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.SwingUtilities;
import jkomd.dominio.Pelicula;

public class PeliculaSalidaVentana implements PeliculaSalida {

    @Override
    public void show(List<Pelicula> lista) {
        PeliculaTabla modeloTabla = new PeliculaTabla(lista);

        SwingUtilities.invokeLater(() -> {
            JTable tabla = new JTable(modeloTabla.getModelo());
            JFrame ventana = new JFrame("Blockbuster Digital");
            ventana.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

            JScrollPane scroll = new JScrollPane(tabla);
            scroll.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
            ventana.add(scroll);

            ventana.setSize(800, 300);
            ventana.setLocationRelativeTo(null);
            ventana.setVisible(true);
        });
    }
}
