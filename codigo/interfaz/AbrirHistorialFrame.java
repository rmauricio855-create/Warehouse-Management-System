package codigo.interfaz;

import codigo.listas.Movimiento;
import codigo.metodos.JsonUtils;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class AbrirHistorialFrame extends JFrame {
    private final JPanel contenedor = new JPanel();

    public AbrirHistorialFrame() {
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

        actualizar.addActionListener(e -> abrirHistorial());
        salir.addActionListener(e -> {
            new MenuSupervisor().setVisible(true);
            dispose();
        });
    }

    private void abrirHistorial() {
        contenedor.removeAll();
        List<Movimiento> movimientos = JsonUtils.leerHistorial();

        for (Movimiento m : movimientos) {
            JLabel label = new JLabel("Id: " + m.getId_producto()
                    + "   Nombre: " + m.getProducto()
                    + "   Movimiento: " + m.getTipo()
                    + "   Cantidad: " + m.getCantidad()
                    + " Fecha: " + m.getFecha()
                    + " Hora: " + m.getHora());
            label.setFont(new Font("Arial", Font.PLAIN, 12));
            contenedor.add(label);
        }

        contenedor.revalidate();
        contenedor.repaint();
    }
}
