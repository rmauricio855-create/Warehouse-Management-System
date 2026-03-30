package codigo.interfaz;

import codigo.listas.Producto;
import codigo.metodos.JsonUtils;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class BuscarProductoFrame extends JFrame {
    private final JTextField textoId = new JTextField();
    private final JLabel labelProducto = new JLabel("<html>Nombre:<br>Precio:<br>Cantidad:</html>");
    private final JLabel labelError = new JLabel("");

    public BuscarProductoFrame() {
        setTitle("Almacen de Productos");
        setSize(420, 250);
        setLayout(null);
        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JLabel titulo = new JLabel("Buscar producto");
        titulo.setFont(new Font("Arial", Font.PLAIN, 16));
        titulo.setBounds(135, 5, 160, 25);
        add(titulo);

        JLabel labelId = new JLabel("Dime el Id del producto: ");
        labelId.setFont(new Font("Arial", Font.PLAIN, 12));
        labelId.setBounds(30, 40, 200, 20);
        add(labelId);

        textoId.setBounds(250, 35, 100, 25);
        add(textoId);

        labelError.setBounds(30, 60, 340, 25);
        labelError.setForeground(Color.RED);
        add(labelError);

        labelProducto.setFont(new Font("Arial", Font.PLAIN, 12));
        labelProducto.setBounds(30, 85, 300, 60);
        add(labelProducto);

        JButton aceptar = new JButton("Aceptar");
        JButton salir = new JButton("Salir");
        aceptar.setBounds(110, 150, 80, 35);
        salir.setBounds(210, 150, 80, 35);
        add(aceptar);
        add(salir);

        aceptar.addActionListener(e -> buscarOpcion());
        salir.addActionListener(e -> {
            new MenuSupervisor().setVisible(true);
            dispose();
        });
        textoId.addActionListener(e -> buscarOpcion());
    }

    private void buscarOpcion() {
        List<Producto> productos = JsonUtils.leerProductos();
        String nIdTexto = textoId.getText().trim();

        textoId.setBorder(UIManager.getBorder("TextField.border"));
        labelError.setForeground(Color.RED);
        labelError.setText("");

        if (!esEnteroPositivo(nIdTexto)) {
            textoId.setBorder(BorderFactory.createLineBorder(Color.RED, 2));
            labelError.setText("Dato erróneo: corrige los campos en rojo");
            return;
        }

        int nId = Integer.parseInt(nIdTexto);
        boolean encontrado = false;

        for (Producto p : productos) {
            if (p.getId() == nId) {
                labelError.setForeground(new Color(0, 128, 0));
                labelError.setText("El producto se encontro correctamente");
                labelProducto.setText("<html>Nombre: " + p.getNombre() + "<br>Precio: " + p.getPrecio() + "<br>Cantidad: " + p.getCantidad() + "</html>");
                encontrado = true;
                break;
            }
        }

        if (!encontrado) {
            labelError.setForeground(Color.RED);
            labelError.setText("No se encontro el producto");
            labelProducto.setText("");
        }

        textoId.setText("");
        textoId.requestFocus();
    }

    private boolean esEnteroPositivo(String valor) {
        try {
            return Integer.parseInt(valor) >= 1;
        } catch (NumberFormatException e) {
            return false;
        }
    }
}
