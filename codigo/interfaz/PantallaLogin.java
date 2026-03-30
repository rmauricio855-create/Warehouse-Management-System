package codigo.interfaz;

import javax.swing.*;
import java.awt.*;

public class PantallaLogin extends JFrame {
    public PantallaLogin() {
        setTitle("Almacen de Productos");
        setSize(300, 120);
        setLayout(null);
        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JLabel label = new JLabel("Ingrese su usario: ");
        label.setFont(new Font("Arial", Font.PLAIN, 16));
        label.setBounds(75, 0, 160, 25);
        add(label);

        JButton botonSupervisor = new JButton("Supervisor");
        JButton botonEmpleado = new JButton("Empleado");
        botonSupervisor.setBounds(30, 35, 110, 30);
        botonEmpleado.setBounds(155, 35, 110, 30);
        add(botonSupervisor);
        add(botonEmpleado);

        botonSupervisor.addActionListener(e -> {
            new MenuSupervisor().setVisible(true);
            dispose();
        });

        botonEmpleado.addActionListener(e -> {
            new EntradasSalidasFrame().setVisible(true);
            dispose();
        });
    }
}
