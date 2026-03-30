package codigo;

import codigo.interfaz.PantallaLogin;
import codigo.metodos.Rutas;

import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        Rutas.inicializar();
        SwingUtilities.invokeLater(() -> new PantallaLogin().setVisible(true));
    }
}
