package codigo.interfaz;

import codigo.listas.Movimiento;
import codigo.listas.Producto;
import codigo.metodos.JsonUtils;

import javax.swing.*;
import java.awt.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class EntradasSalidasFrame extends JFrame {
    private final JTextField textoId = new JTextField();
    private final JTextField textoCantidad = new JTextField();
    private final JLabel labelError = new JLabel("");
    private final JLabel labelError2 = new JLabel("");
    private final JLabel labelProducto = new JLabel("<html>Nombre:<br>Precio:<br>Cantidad:</html>");
    private final JRadioButton entrada = new JRadioButton("Entrada");
    private final JRadioButton salida = new JRadioButton("Salida");

    public EntradasSalidasFrame() {
        setTitle("Almacen de Productos");
        setSize(470, 350);
        setLayout(null);
        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JLabel titulo = new JLabel("Entradas y Salidas");
        titulo.setFont(new Font("Arial", Font.PLAIN, 16));
        titulo.setBounds(150, 5, 170, 25);
        add(titulo);

        JLabel labelId = new JLabel("Dime el Id del producto que necesitas: ");
        labelId.setFont(new Font("Arial", Font.PLAIN, 12));
        labelId.setBounds(30, 40, 260, 20);
        add(labelId);

        JLabel labelEntradaSalida = new JLabel("Selecione una opcion: ");
        labelEntradaSalida.setFont(new Font("Arial", Font.PLAIN, 12));
        labelEntradaSalida.setBounds(30, 150, 150, 20);
        add(labelEntradaSalida);

        JLabel labelCantidad = new JLabel("Cantidad:");
        labelCantidad.setFont(new Font("Arial", Font.PLAIN, 12));
        labelCantidad.setBounds(30, 180, 70, 20);
        add(labelCantidad);

        labelError.setBounds(30, 60, 340, 25);
        labelError.setForeground(Color.RED);
        add(labelError);

        labelError2.setBounds(30, 210, 340, 25);
        add(labelError2);

        labelProducto.setFont(new Font("Arial", Font.PLAIN, 12));
        labelProducto.setBounds(30, 85, 300, 60);
        add(labelProducto);

        textoId.setBounds(300, 35, 50, 25);
        textoCantidad.setBounds(95, 175, 50, 25);
        add(textoId);
        add(textoCantidad);

        JButton botonBuscar = new JButton("Buscar");
        botonBuscar.setBounds(355, 34, 80, 27);
        add(botonBuscar);

        JButton botonAceptar = new JButton("Aceptar");
        JButton botonSalir = new JButton("Salir");
        botonAceptar.setBounds(280, 250, 80, 35);
        botonSalir.setBounds(370, 250, 70, 35);
        add(botonAceptar);
        add(botonSalir);

        ButtonGroup group = new ButtonGroup();
        group.add(entrada);
        group.add(salida);
        entrada.setBounds(185, 150, 90, 20);
        salida.setBounds(285, 150, 80, 20);
        add(entrada);
        add(salida);

        botonBuscar.addActionListener(e -> {
            buscarOpcion();
            entrada.setSelected(true);
            textoCantidad.requestFocus();
        });
        botonAceptar.addActionListener(e -> {
            buscarOpcion();
            entradaSalidad();
        });
        botonSalir.addActionListener(e -> {
            new PantallaLogin().setVisible(true);
            dispose();
        });

        textoId.addActionListener(e -> botonBuscar.doClick());
        textoCantidad.addActionListener(e -> botonAceptar.doClick());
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
    }

    private void entradaSalidad() {
        List<Producto> productos = JsonUtils.leerProductos();
        String cantidadTexto = textoCantidad.getText().trim();
        String nIdTexto = textoId.getText().trim();

        textoCantidad.setBorder(UIManager.getBorder("TextField.border"));
        textoId.setBorder(UIManager.getBorder("TextField.border"));
        labelError.setForeground(Color.RED);
        labelError.setText("");

        boolean error = false;
        if (!esEnteroPositivo(cantidadTexto)) {
            textoCantidad.setBorder(BorderFactory.createLineBorder(Color.RED, 2));
            error = true;
        }
        if (!esEnteroPositivo(nIdTexto)) {
            textoId.setBorder(BorderFactory.createLineBorder(Color.RED, 2));
            error = true;
        }
        if (error) {
            labelError.setText("Dato erróneo: corrige los campos en rojo");
            return;
        }

        int cantidad = Integer.parseInt(cantidadTexto);
        int nId = Integer.parseInt(nIdTexto);
        Movimiento movimiento = null;

        LocalDateTime ahora = LocalDateTime.now();
        String fecha = ahora.format(DateTimeFormatter.ofPattern("yyyy-MM-dd"));
        String hora = ahora.format(DateTimeFormatter.ofPattern("HH:mm:ss"));

        for (Producto p : productos) {
            if (p.getId() == nId) {
                if (entrada.isSelected()) {
                    p.setCantidad(p.getCantidad() + cantidad);
                    labelError2.setForeground(new Color(0, 128, 0));
                    labelError2.setText("Modificacion Exitosa");
                    textoCantidad.setText("");
                    movimiento = new Movimiento(nId, p.getNombre(), "Entrada", cantidad, fecha, hora);
                    break;
                } else if (salida.isSelected()) {
                    if (p.getCantidad() >= cantidad) {
                        p.setCantidad(p.getCantidad() - cantidad);
                        labelError2.setForeground(new Color(0, 128, 0));
                        labelError2.setText("Modificacion Exitosa");
                        textoCantidad.setText("");
                        movimiento = new Movimiento(nId, p.getNombre(), "Salida", cantidad, fecha, hora);
                    } else {
                        labelError2.setForeground(Color.RED);
                        labelError2.setText("Cantidad insuficiente");
                    }
                    break;
                } else {
                    labelError2.setForeground(Color.RED);
                    labelError2.setText("No se pudo hacerla operacion");
                    break;
                }
            }
        }

        JsonUtils.guardarProductos(productos);

        List<Movimiento> historial = JsonUtils.leerHistorial();
        if (movimiento != null) {
            historial.add(movimiento);
        }
        JsonUtils.guardarHistorial(historial);

        buscarOpcion();
    }

    private boolean esEnteroPositivo(String valor) {
        try {
            return Integer.parseInt(valor) >= 1;
        } catch (NumberFormatException e) {
            return false;
        }
    }
}
