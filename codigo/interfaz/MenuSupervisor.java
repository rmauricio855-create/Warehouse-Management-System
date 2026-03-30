package codigo.interfaz;

import javax.swing.*;
import java.awt.*;

public class MenuSupervisor extends JFrame {
    private final JTextField cuadroTexto = new JTextField();
    private final JLabel labelError = new JLabel("");

    public MenuSupervisor() {
        setTitle("Menu principal: ");
        setSize(290, 300);
        setLayout(null);
        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JLabel labelTitulo = new JLabel("Menu principal: ");
        labelTitulo.setFont(new Font("Arial", Font.PLAIN, 16));
        labelTitulo.setBounds(70, 0, 150, 25);
        add(labelTitulo);

        JLabel labelOpciones = new JLabel("<html>"
                + "(1) Agregar productos<br>"
                + "(2) Editar productos<br>"
                + "(3) Eliminar productos<br>"
                + "(4) Buscar producto<br>"
                + "(5) Lista de productos<br>"
                + "(6) Historial<br>"
                + "Inserta la opcion:" 
                + "</html>");
        labelOpciones.setFont(new Font("Arial", Font.PLAIN, 12));
        labelOpciones.setBounds(20, 20, 200, 140);
        add(labelOpciones);

        cuadroTexto.setBounds(155, 145, 40, 25);
        add(cuadroTexto);

        labelError.setFont(new Font("Arial", Font.PLAIN, 10));
        labelError.setForeground(Color.RED);
        labelError.setBounds(40, 170, 220, 30);
        add(labelError);

        JButton botonAceptar = new JButton("Aceptar");
        JButton botonSalir = new JButton("Salir");
        botonAceptar.setBounds(45, 210, 80, 35);
        botonSalir.setBounds(145, 210, 80, 35);
        add(botonAceptar);
        add(botonSalir);

        botonAceptar.addActionListener(e -> procesarOpcion());
        botonSalir.addActionListener(e -> {
            new PantallaLogin().setVisible(true);
            dispose();
        });
        cuadroTexto.addActionListener(e -> procesarOpcion());
    }

    private void procesarOpcion() {
        String opcionTexto = cuadroTexto.getText().trim();
        cuadroTexto.setBorder(UIManager.getBorder("TextField.border"));
        labelError.setText("");

        if (opcionTexto.isEmpty()) {
            cuadroTexto.setBorder(BorderFactory.createLineBorder(Color.RED, 2));
            labelError.setText("Dato erroneo: corrige el campo");
            return;
        }

        int opcion;
        try {
            opcion = Integer.parseInt(opcionTexto);
        } catch (NumberFormatException e) {
            cuadroTexto.setBorder(BorderFactory.createLineBorder(Color.RED, 2));
            labelError.setText("Dato erroneo: corrige el campo");
            return;
        }

        switch (opcion) {
            case 1 -> abrir(new AgregarProductoFrame());
            case 2 -> abrir(new EditarProductoFrame());
            case 3 -> abrir(new EliminarProductoFrame());
            case 4 -> abrir(new BuscarProductoFrame());
            case 5 -> abrir(new ProductosFrame());
            case 6 -> abrir(new AbrirHistorialFrame());
            default -> {
                labelError.setText("Dato erroneo: corrige el campo");
                cuadroTexto.setBorder(BorderFactory.createLineBorder(Color.RED, 2));
            }
        }
    }

    private void abrir(JFrame frame) {
        frame.setVisible(true);
        dispose();
    }
}
