package codigo.interfaz;

import codigo.listas.Producto;
import codigo.metodos.JsonUtils;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class EditarProductoFrame extends JFrame {
    private final JTextField textoId = new JTextField();
    private final JTextField texto1 = new JTextField();
    private final JTextField texto2 = new JTextField();
    private final JTextField texto3 = new JTextField();
    private final JLabel labelError = new JLabel("");

    public EditarProductoFrame() {
        setTitle("Almacen de Productos");
        setSize(430, 280);
        setLayout(null);
        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JLabel titulo = new JLabel("Editar producto");
        titulo.setFont(new Font("Arial", Font.PLAIN, 16));
        titulo.setBounds(135, 5, 160, 25);
        add(titulo);

        addLabel("Dime el Id del producto: ", 30, 45);
        addLabel("Dime el nombre del producto: ", 30, 75);
        addLabel("Dime el precio del producto: ", 30, 105);
        addLabel("Dime la cantidad del producto: ", 30, 135);

        configurarCampo(textoId, 250, 40);
        configurarCampo(texto1, 250, 70);
        configurarCampo(texto2, 250, 100);
        configurarCampo(texto3, 250, 130);

        labelError.setBounds(30, 160, 340, 25);
        labelError.setForeground(Color.RED);
        add(labelError);

        JButton aceptar = new JButton("Aceptar");
        JButton salir = new JButton("Salir");
        aceptar.setBounds(110, 190, 80, 35);
        salir.setBounds(210, 190, 80, 35);
        add(aceptar);
        add(salir);

        aceptar.addActionListener(e -> editarOpcion());
        salir.addActionListener(e -> {
            new MenuSupervisor().setVisible(true);
            dispose();
        });

        textoId.addActionListener(e -> texto1.requestFocus());
        texto1.addActionListener(e -> texto2.requestFocus());
        texto2.addActionListener(e -> texto3.requestFocus());
        texto3.addActionListener(e -> editarOpcion());
    }

    private void editarOpcion() {
        List<Producto> productos = JsonUtils.leerProductos();
        String nIdTexto = textoId.getText().trim();
        String nNombre = texto1.getText().trim();
        String nPrecioTexto = texto2.getText().trim();
        String nCantidadTexto = texto3.getText().trim();

        resetErrores();
        boolean error = false;

        if (!esEnteroPositivo(nIdTexto)) {
            marcarError(textoId);
            error = true;
        }
        if (nNombre.isEmpty()) {
            marcarError(texto1);
            error = true;
        }
        if (!esDoubleValido(nPrecioTexto)) {
            marcarError(texto2);
            error = true;
        }
        if (!esEnteroPositivo(nCantidadTexto)) {
            marcarError(texto3);
            error = true;
        }
        if (error) {
            labelError.setText("Dato erróneo: corrige los campos en rojo");
            return;
        }

        int nId = Integer.parseInt(nIdTexto);
        double nPrecio = Double.parseDouble(nPrecioTexto);
        int nCantidad = Integer.parseInt(nCantidadTexto);

        boolean modificado = false;
        for (Producto p : productos) {
            if (p.getId() == nId) {
                p.setNombre(nNombre);
                p.setPrecio(nPrecio);
                p.setCantidad(nCantidad);
                modificado = true;
                labelError.setForeground(new Color(0, 128, 0));
                labelError.setText("Producto editado correctamente");
                break;
            }
        }

        if (!modificado) {
            labelError.setForeground(Color.RED);
            labelError.setText("No se encontro el producto");
        }

        JsonUtils.guardarProductos(productos);
        textoId.setText("");
        texto1.setText("");
        texto2.setText("");
        texto3.setText("");
        textoId.requestFocus();
    }

    private void addLabel(String texto, int x, int y) {
        JLabel label = new JLabel(texto);
        label.setFont(new Font("Arial", Font.PLAIN, 12));
        label.setBounds(x, y, 210, 20);
        add(label);
    }

    private void configurarCampo(JTextField campo, int x, int y) {
        campo.setBounds(x, y, 100, 25);
        add(campo);
    }

    private void resetErrores() {
        textoId.setBorder(UIManager.getBorder("TextField.border"));
        texto1.setBorder(UIManager.getBorder("TextField.border"));
        texto2.setBorder(UIManager.getBorder("TextField.border"));
        texto3.setBorder(UIManager.getBorder("TextField.border"));
        labelError.setForeground(Color.RED);
        labelError.setText("");
    }

    private void marcarError(JTextField campo) {
        campo.setBorder(BorderFactory.createLineBorder(Color.RED, 2));
    }

    private boolean esDoubleValido(String valor) {
        try {
            return !valor.isBlank() && Double.parseDouble(valor) >= 0;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    private boolean esEnteroPositivo(String valor) {
        try {
            return Integer.parseInt(valor) >= 1;
        } catch (NumberFormatException e) {
            return false;
        }
    }
}
