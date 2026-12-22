package jkomd.presentacion;

import jkomd.dominio.Pelicula;
import jkomd.infraestructura.PeliculaRepositorio;
import javax.swing.*;
import java.awt.BorderLayout;
import java.util.List;

public class PeliculaVentana implements PeliculaSalida {
    // Atributos
    private PeliculaRepositorio repo;
    private String titulo;
    private int ancho;
    private int alto;

    // Constructor
    public PeliculaVentana(PeliculaRepositorio repo, String titulo, int ancho, int alto) {
        this.repo = repo;
        this.titulo = titulo;
        this.ancho = ancho;
        this.alto = alto;
    }

    @Override
    public void show(List<Pelicula> lista) {
        SwingUtilities.invokeLater(() -> dibujar(lista));
    }

    private void dibujar(List<Pelicula> lista) {
        JFrame ventana = new JFrame(this.titulo);
        ventana.setSize(this.ancho, this.alto);
        ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        ventana.setLocationRelativeTo(null);

        PeliculaTabla tabla = new PeliculaTabla(lista);
        PeliculaFormulario formulario = new PeliculaFormulario();

        JPanel panelIzquierdo = new JPanel(new BorderLayout());
        panelIzquierdo.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        panelIzquierdo.add(formulario.getPanel(), BorderLayout.NORTH);

        ventana.add(panelIzquierdo, BorderLayout.WEST);
        ventana.add(tabla.getPanel(), BorderLayout.CENTER);

        // Evento click en la tabla
        tabla.getTabla().getSelectionModel().addListSelectionListener(
            e -> {
                if (!e.getValueIsAdjusting()) {
                    Pelicula pelicula = tabla.getPeliculaSeleccionada();
                    if (pelicula != null) formulario.cargarDatos(pelicula);
                }
            }
        );

        // Evento click en el botón grabar
        formulario.getBtnGrabar().addActionListener(
            e -> {
                Pelicula pelicula = formulario.leerDatos();
                repo.grabar(pelicula);
                JOptionPane.showMessageDialog(ventana, "Película grabada en la base de datos");
            }
        );

        ventana.setVisible(true);
    }
}
