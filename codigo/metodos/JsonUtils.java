package codigo.metodos;

import codigo.listas.Movimiento;
import codigo.listas.Producto;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public final class JsonUtils {
    private JsonUtils() {}

    public static List<Producto> leerProductos() {
        try {
            String json = Files.readString(Rutas.PRODUCTOS, StandardCharsets.UTF_8).trim();
            if (json.isEmpty() || json.equals("[]")) {
                return new ArrayList<>();
            }

            List<Producto> productos = new ArrayList<>();
            for (String objeto : extraerObjetos(json)) {
                int id = extraerInt(objeto, "id", 0);
                String nombre = extraerString(objeto, "nombre", "");
                double precio = extraerDouble(objeto, "precio", 0.0);
                int cantidad = extraerInt(objeto, "cantidad", 0);
                productos.add(new Producto(id, nombre, precio, cantidad));
            }
            return productos;
        } catch (IOException e) {
            return new ArrayList<>();
        }
    }

    public static void guardarProductos(List<Producto> productos) {
        StringBuilder sb = new StringBuilder();
        sb.append("[\n");
        for (int i = 0; i < productos.size(); i++) {
            Producto p = productos.get(i);
            sb.append("    {\n");
            sb.append("        \"id\": ").append(p.getId()).append(",\n");
            sb.append("        \"nombre\": \"").append(escapar(p.getNombre())).append("\",\n");
            sb.append("        \"precio\": ").append(formatearDouble(p.getPrecio())).append(",\n");
            sb.append("        \"cantidad\": ").append(p.getCantidad()).append("\n");
            sb.append("    }");
            if (i < productos.size() - 1) {
                sb.append(",");
            }
            sb.append("\n");
        }
        sb.append("]");
        escribir(Rutas.PRODUCTOS, sb.toString(), "productos.json");
    }

    public static List<Movimiento> leerHistorial() {
        try {
            String json = Files.readString(Rutas.HISTORIAL, StandardCharsets.UTF_8).trim();
            if (json.isEmpty() || json.equals("[]")) {
                return new ArrayList<>();
            }

            List<Movimiento> historial = new ArrayList<>();
            for (String objeto : extraerObjetos(json)) {
                int idProducto = extraerInt(objeto, "Id_producto", 0);
                String producto = extraerString(objeto, "Producto", "");
                String tipo = extraerString(objeto, "Tipo", "");
                int cantidad = extraerInt(objeto, "Cantidad", 0);
                String fecha = extraerString(objeto, "Fecha", "");
                String hora = extraerString(objeto, "Hora", "");
                historial.add(new Movimiento(idProducto, producto, tipo, cantidad, fecha, hora));
            }
            return historial;
        } catch (IOException e) {
            return new ArrayList<>();
        }
    }

    public static void guardarHistorial(List<Movimiento> historial) {
        StringBuilder sb = new StringBuilder();
        sb.append("[\n");
        for (int i = 0; i < historial.size(); i++) {
            Movimiento m = historial.get(i);
            sb.append("    {\n");
            sb.append("        \"Id_producto\": ").append(m.getId_producto()).append(",\n");
            sb.append("        \"Producto\": \"").append(escapar(m.getProducto())).append("\",\n");
            sb.append("        \"Tipo\": \"").append(escapar(m.getTipo())).append("\",\n");
            sb.append("        \"Cantidad\": ").append(m.getCantidad()).append(",\n");
            sb.append("        \"Fecha\": \"").append(escapar(m.getFecha())).append("\",\n");
            sb.append("        \"Hora\": \"").append(escapar(m.getHora())).append("\"\n");
            sb.append("    }");
            if (i < historial.size() - 1) {
                sb.append(",");
            }
            sb.append("\n");
        }
        sb.append("]");
        escribir(Rutas.HISTORIAL, sb.toString(), "Historial_entradas_y_salidas.json");
    }

    public static int generarId(List<Producto> productos) {
        int max = 0;
        for (Producto producto : productos) {
            if (producto.getId() > max) {
                max = producto.getId();
            }
        }
        return max + 1;
    }

    private static List<String> extraerObjetos(String json) {
        List<String> objetos = new ArrayList<>();
        boolean dentroDeCadena = false;
        boolean escapando = false;
        int profundidad = 0;
        int inicio = -1;

        for (int i = 0; i < json.length(); i++) {
            char c = json.charAt(i);

            if (escapando) {
                escapando = false;
                continue;
            }

            if (c == '\\' && dentroDeCadena) {
                escapando = true;
                continue;
            }

            if (c == '"') {
                dentroDeCadena = !dentroDeCadena;
                continue;
            }

            if (dentroDeCadena) {
                continue;
            }

            if (c == '{') {
                if (profundidad == 0) {
                    inicio = i;
                }
                profundidad++;
            } else if (c == '}') {
                profundidad--;
                if (profundidad == 0 && inicio >= 0) {
                    objetos.add(json.substring(inicio, i + 1));
                    inicio = -1;
                }
            }
        }
        return objetos;
    }

    private static String extraerString(String objeto, String clave, String defecto) {
        Pattern pattern = Pattern.compile("\\\"" + Pattern.quote(clave) + "\\\"\\s*:\\s*\\\"((?:\\\\.|[^\\\\\"])*)\\\"");
        Matcher matcher = pattern.matcher(objeto);
        if (matcher.find()) {
            return desescapar(matcher.group(1));
        }
        return defecto;
    }

    private static int extraerInt(String objeto, String clave, int defecto) {
        Pattern pattern = Pattern.compile("\\\"" + Pattern.quote(clave) + "\\\"\\s*:\\s*(-?\\d+)");
        Matcher matcher = pattern.matcher(objeto);
        if (matcher.find()) {
            try {
                return Integer.parseInt(matcher.group(1));
            } catch (NumberFormatException e) {
                return defecto;
            }
        }
        return defecto;
    }

    private static double extraerDouble(String objeto, String clave, double defecto) {
        Pattern pattern = Pattern.compile("\\\"" + Pattern.quote(clave) + "\\\"\\s*:\\s*(-?\\d+(?:\\.\\d+)?)");
        Matcher matcher = pattern.matcher(objeto);
        if (matcher.find()) {
            try {
                return Double.parseDouble(matcher.group(1));
            } catch (NumberFormatException e) {
                return defecto;
            }
        }
        return defecto;
    }

    private static void escribir(java.nio.file.Path ruta, String contenido, String nombreArchivo) {
        try {
            Files.writeString(ruta, contenido, StandardCharsets.UTF_8);
        } catch (IOException e) {
            throw new RuntimeException("No se pudo guardar " + nombreArchivo, e);
        }
    }

    private static String escapar(String valor) {
        return valor
                .replace("\\", "\\\\")
                .replace("\"", "\\\"")
                .replace("\n", "\\n")
                .replace("\r", "\\r")
                .replace("\t", "\\t");
    }

    private static String desescapar(String valor) {
        StringBuilder sb = new StringBuilder();
        boolean escapando = false;

        for (int i = 0; i < valor.length(); i++) {
            char c = valor.charAt(i);
            if (escapando) {
                switch (c) {
                    case 'n' -> sb.append('\n');
                    case 'r' -> sb.append('\r');
                    case 't' -> sb.append('\t');
                    case '\\' -> sb.append('\\');
                    case '"' -> sb.append('"');
                    default -> sb.append(c);
                }
                escapando = false;
            } else if (c == '\\') {
                escapando = true;
            } else {
                sb.append(c);
            }
        }

        if (escapando) {
            sb.append('\\');
        }
        return sb.toString();
    }

    private static String formatearDouble(double valor) {
        if (valor == Math.rint(valor)) {
            return String.format(java.util.Locale.US, "%.1f", valor);
        }
        return java.math.BigDecimal.valueOf(valor).stripTrailingZeros().toPlainString();
    }
}
