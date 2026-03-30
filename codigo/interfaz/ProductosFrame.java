package codigo.interfaz;

import codigo.listas.Producto;
import codigo.metodos.JsonUtils;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class ProductosFrame extends JFrame {
    private final JPanel contenedor = new JPanel();

    public ProductosFrame() {
        setTitle("Almacen de Productos");
        setSize(620, 450);
        setLayout(null);
        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JLabel titulo = new JLabel("Lista de productos");
        titulo.setFont(new Font("Arial", Font.PLAIN, 16));
        titulo.setBounds(220, 10, 180, 25);
        add(titulo);

        JButton actualizar = new JButton("Actualizar");
        JButton salir = new JButton("Salir");
        actualizar.setBounds(180, 360, 100, 35);
        salir.setBounds(300, 360, 100, 35);
        add(actualizar);
        add(salir);

        contenedor.setLayout(new BoxLayout(contenedor, BoxLayout.Y_AXIS));
        JScrollPane scroll = new JScrollPane(contenedor);
        scroll.setBounds(20, 50, 560, 280);
        add(scroll);

        actualizar.addActionListener(e -> mostrarProductos());
        salir.addActionListener(e -> {
            new MenuSupervisor().setVisible(true);
            dispose();
        });
    }

    private void mostrarProductos() {
        contenedor.removeAll();
        List<Producto> productos = JsonUtils.leerProductos();

        for (Producto p : productos) {
            JLabel label = new JLabel("Id: " + p.getId() + "   Nombre: " + p.getNombre() + "   Precio: " + p.getPrecio() + "   Cantidad: " + p.getCantidad());
            label.setFont(new Font("Arial", Font.PLAIN, 12));
            contenedor.add(label);
        }

        contenedor.revalidate();
        contenedor.repaint();
    }
}
