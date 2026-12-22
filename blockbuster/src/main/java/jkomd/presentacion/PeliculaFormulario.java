package jkomd.presentacion;

import java.awt.BorderLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.util.List;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;
import javax.swing.table.DefaultTableModel;
import jkomd.dominio.Pelicula;

public class PeliculaFormulario implements PeliculaSalida {

    // Atributos
    private DefaultTableModel modelo;
    private JTextField txtCodigo;
    private JTextField txtTitulo;
    private JTextField txtGenero;
    private JTextField txtAnio;
    private JTextField txtPrecio;
    private JTextField txtStock;
    private JTextField txtEstado;

    // Métodos
    @Override
    public void show(List<Pelicula> lista) {
        modelo = new PeliculaTabla(lista).getModelo();
        SwingUtilities.invokeLater(() -> crearVentana());
    }

    private void crearVentana() {
        // Campos del formulario
        txtCodigo = new JTextField(15);
        txtTitulo = new JTextField(15);
        txtGenero = new JTextField(15);
        txtAnio = new JTextField(15);
        txtPrecio = new JTextField(15);
        txtStock = new JTextField(15);
        txtEstado = new JTextField(15);

        JPanel panelCampos = new JPanel(new GridLayout(7, 2, 5, 10));
        panelCampos.add(etiqueta("Código:"));
        panelCampos.add(txtCodigo);
        panelCampos.add(etiqueta("Título:"));
        panelCampos.add(txtTitulo);
        panelCampos.add(etiqueta("Género:"));
        panelCampos.add(txtGenero);
        panelCampos.add(etiqueta("Año:"));
        panelCampos.add(txtAnio);
        panelCampos.add(etiqueta("Precio Alquiler:"));
        panelCampos.add(txtPrecio);
        panelCampos.add(etiqueta("Stock:"));
        panelCampos.add(txtStock);
        panelCampos.add(etiqueta("Estado:"));
        panelCampos.add(txtEstado);

        // Botones
        JButton btnConsultar = new JButton("Consultar");
        JButton btnGrabar = new JButton("Grabar");
        JButton btnBorrar = new JButton("Borrar");

        btnConsultar.addActionListener(e -> consultar());
        btnGrabar.addActionListener(e -> grabar());
        btnBorrar.addActionListener(e -> borrar());

        JPanel panelBotones = new JPanel(new GridLayout(1, 3, 10, 0));
        panelBotones.add(btnConsultar);
        panelBotones.add(btnGrabar);
        panelBotones.add(btnBorrar);

        JPanel arriba = new JPanel(new BorderLayout(0, 15));
        arriba.add(panelCampos, BorderLayout.NORTH);
        arriba.add(panelBotones, BorderLayout.SOUTH);

        JPanel panelFormulario = new JPanel(new BorderLayout());
        panelFormulario.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        panelFormulario.add(arriba, BorderLayout.NORTH);

        // Tabla con barra de desplazamiento
        JTable tabla = new JTable(modelo);
        JScrollPane scroll = new JScrollPane(tabla);
        scroll.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);

        // Ventana
        JFrame ventana = new JFrame("Formulario de películas - Blockbuster");
        ventana.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        ventana.setLayout(new BorderLayout());
        ventana.add(panelFormulario, BorderLayout.WEST);
        ventana.add(scroll, BorderLayout.CENTER);
        ventana.setSize(1050, 420);
        ventana.setLocationRelativeTo(null);
        ventana.setVisible(true);
    }

    private JLabel etiqueta(String texto) {
        JLabel etiqueta = new JLabel(texto);
        etiqueta.setFont(etiqueta.getFont().deriveFont(Font.BOLD));
        return etiqueta;
    }

    // Busca la fila de la tabla que tiene ese código (columna 1). Devuelve -1 si no existe.
    private int buscarFila(String codigo) {
        for (int i = 0; i < modelo.getRowCount(); i++) {
            if (modelo.getValueAt(i, 1).toString().trim().equals(codigo)) {
                return i;
            }
        }
        return -1;
    }

    // Vuelve a numerar la primera columna después de agregar o borrar
    private void renumerar() {
        for (int i = 0; i < modelo.getRowCount(); i++) {
            modelo.setValueAt(i + 1, i, 0);
        }
    }

    private void limpiar() {
        txtCodigo.setText("");
        txtTitulo.setText("");
        txtGenero.setText("");
        txtAnio.setText("");
        txtPrecio.setText("");
        txtStock.setText("");
        txtEstado.setText("");
    }

    private void mensaje(String texto) {
        JOptionPane.showMessageDialog(null, texto);
    }

    private void consultar() {
        String codigo = txtCodigo.getText().trim();
        int fila = buscarFila(codigo);

        if (fila == -1) {
            mensaje("No se encontró una película con ese código");
            return;
        }
        txtTitulo.setText(modelo.getValueAt(fila, 2).toString().trim());
        txtGenero.setText(modelo.getValueAt(fila, 3).toString().trim());
        txtAnio.setText(modelo.getValueAt(fila, 4).toString().trim());
        txtPrecio.setText(modelo.getValueAt(fila, 5).toString().replace("$", "").trim());
        txtStock.setText(modelo.getValueAt(fila, 6).toString().trim());
        txtEstado.setText(modelo.getValueAt(fila, 7).toString().trim());
    }

    private void grabar() {
        String codigo = txtCodigo.getText().trim();
        String titulo = txtTitulo.getText().trim();
        String genero = txtGenero.getText().trim();
        String anio = txtAnio.getText().trim();
        String precio = txtPrecio.getText().trim();
        String stock = txtStock.getText().trim();
        String estado = txtEstado.getText().trim();

        if (codigo.isEmpty()) {
            mensaje("Escribe el código de la película");
            return;
        }

        int fila = buscarFila(codigo);
        if (fila == -1) {
            Object[] nueva = {modelo.getRowCount() + 1, codigo, titulo, genero, anio, "$" + precio, stock, estado};
            modelo.addRow(nueva);
        } else {
            modelo.setValueAt(titulo, fila, 2);
            modelo.setValueAt(genero, fila, 3);
            modelo.setValueAt(anio, fila, 4);
            modelo.setValueAt("$" + precio, fila, 5);
            modelo.setValueAt(stock, fila, 6);
            modelo.setValueAt(estado, fila, 7);
        }
        limpiar();
    }

    private void borrar() {
        String codigo = txtCodigo.getText().trim();
        int fila = buscarFila(codigo);

        if (fila == -1) {
            mensaje("No se encontró una película con ese código");
            return;
        }
        modelo.removeRow(fila);
        renumerar();
        limpiar();
    }
}
