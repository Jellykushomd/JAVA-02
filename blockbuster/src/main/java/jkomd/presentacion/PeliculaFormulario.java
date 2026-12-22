package jkomd.presentacion;

import jkomd.dominio.Pelicula;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.JPanel;
import javax.swing.JButton;
import java.awt.GridLayout;

public class PeliculaFormulario {
    private JPanel panel;

    private JTextField txtCodigo;
    private JTextField txtTitulo;
    private JTextField txtGenero;
    private JTextField txtAnio;
    private JTextField txtPrecio;
    private JTextField txtStock;
    private JTextField txtEstado;

    private JButton btnGrabar;
    private JButton btnBorrar;

    public PeliculaFormulario() {
        JLabel lblCodigo = new JLabel("Código:");
        JLabel lblTitulo = new JLabel("Título:");
        JLabel lblGenero = new JLabel("Género:");
        JLabel lblAnio = new JLabel("Año:");
        JLabel lblPrecio = new JLabel("Precio:");
        JLabel lblStock = new JLabel("Stock:");
        JLabel lblEstado = new JLabel("Estado:");

        this.txtCodigo = new JTextField(12);
        this.txtTitulo = new JTextField(12);
        this.txtGenero = new JTextField(12);
        this.txtAnio = new JTextField(12);
        this.txtPrecio = new JTextField(12);
        this.txtStock = new JTextField(12);
        this.txtEstado = new JTextField(12);

        this.btnGrabar = new JButton("Grabar");
        this.btnBorrar = new JButton("Borrar");

        this.panel = new JPanel(new GridLayout(0, 2, 5, 5));

        panel.add(lblCodigo);
        panel.add(txtCodigo);

        panel.add(lblTitulo);
        panel.add(txtTitulo);

        panel.add(lblGenero);
        panel.add(txtGenero);

        panel.add(lblAnio);
        panel.add(txtAnio);

        panel.add(lblPrecio);
        panel.add(txtPrecio);

        panel.add(lblStock);
        panel.add(txtStock);

        panel.add(lblEstado);
        panel.add(txtEstado);

        panel.add(btnGrabar);
        panel.add(btnBorrar);
    }

    public JPanel getPanel() { return panel; }
    public JButton getBtnGrabar() { return btnGrabar; }
    public JButton getBtnBorrar() { return btnBorrar; }

    public Pelicula leerDatos() {
        String codigo = this.txtCodigo.getText();
        String titulo = this.txtTitulo.getText();
        String genero = this.txtGenero.getText();
        int anio = Integer.parseInt(this.txtAnio.getText());
        double precio = Double.parseDouble(this.txtPrecio.getText());
        int stock = Integer.parseInt(this.txtStock.getText());
        String estado = this.txtEstado.getText();

        return new Pelicula(codigo, titulo, genero, anio, precio, stock, estado);
    }

    public void cargarDatos(Pelicula pelicula) {
        this.txtCodigo.setText(pelicula.getCodigo());
        this.txtTitulo.setText(pelicula.getTitulo());
        this.txtGenero.setText(pelicula.getGenero());
        this.txtAnio.setText(String.valueOf(pelicula.getAnio()));
        this.txtPrecio.setText(String.valueOf(pelicula.getPrecioAlquiler()));
        this.txtStock.setText(String.valueOf(pelicula.getStockDisponible()));
        this.txtEstado.setText(pelicula.getEstado());
    }
}
