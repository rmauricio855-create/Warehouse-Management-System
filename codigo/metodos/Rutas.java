package codigo.metodos;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public final class Rutas {
    private Rutas() {}

    public static final Path BASE = Paths.get(System.getProperty("user.dir"), "Archivos");
    public static final Path PRODUCTOS = BASE.resolve("productos.json");
    public static final Path HISTORIAL = BASE.resolve("Historial_entradas_y_salidas.json");

    public static void inicializar() {
        try {
            Files.createDirectories(BASE);
            if (Files.notExists(PRODUCTOS)) {
                Files.writeString(PRODUCTOS, "[]");
            }
            if (Files.notExists(HISTORIAL)) {
                Files.writeString(HISTORIAL, "[]");
            }
        } catch (Exception e) {
            throw new RuntimeException("No se pudieron inicializar los archivos de datos", e);
        }
    }
}
