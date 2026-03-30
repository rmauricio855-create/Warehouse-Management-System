package codigo.interfaz;

import codigo.listas.Producto;
import codigo.metodos.JsonUtils;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class EliminarProductoFrame extends JFrame {
    private final JTextField textoId = new JTextField();
    private final JLabel labelError = new JLabel("");

    public EliminarProductoFrame() {
        setTitle("Almacen de Productos");
        setSize(380, 180);
        setLayout(null);
        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JLabel titulo = new JLabel("Eliminar producto");
        titulo.setFont(new Font("Arial", Font.PLAIN, 16));
        titulo.setBounds(110, 5, 170, 25);
        add(titulo);

        JLabel labelId = new JLabel("Dime el Id del producto: ");
        labelId.setFont(new Font("Arial", Font.PLAIN, 12));
        labelId.setBounds(30, 35, 170, 20);
        add(labelId);

        textoId.setBounds(200, 30, 100, 25);
        add(textoId);

        labelError.setBounds(30, 60, 320, 25);
        labelError.setForeground(Color.RED);
        add(labelError);

        JButton aceptar = new JButton("Aceptar");
        JButton salir = new JButton("Salir");
        aceptar.setBounds(95, 90, 80, 35);
        salir.setBounds(195, 90, 80, 35);
        add(aceptar);
        add(salir);

        aceptar.addActionListener(e -> eliminarOpcion());
        salir.addActionListener(e -> {
            new MenuSupervisor().setVisible(true);
            dispose();
        });
        textoId.addActionListener(e -> eliminarOpcion());
    }

    private void eliminarOpcion() {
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
        List<Producto> productosGuardados = new ArrayList<>();
        int idNuevo = 0;

        for (Producto p : productos) {
            if (p.getId() != nId) {
                idNuevo++;
                p.setId(idNuevo);
                productosGuardados.add(p);
            }
        }

        if (productos.size() != productosGuardados.size()) {
            labelError.setForeground(new Color(0, 128, 0));
            labelError.setText("El producto se elimino correctamente");
        } else {
            labelError.setForeground(Color.RED);
            labelError.setText("No se encontro el producto");
        }

        JsonUtils.guardarProductos(productosGuardados);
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
