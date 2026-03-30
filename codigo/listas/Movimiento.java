package codigo.listas;

public class Movimiento {
    private int Id_producto;
    private String Producto;
    private String Tipo;
    private int Cantidad;
    private String Fecha;
    private String Hora;

    public Movimiento() {
    }

    public Movimiento(int idProducto, String producto, String tipo, int cantidad, String fecha, String hora) {
        this.Id_producto = idProducto;
        this.Producto = producto;
        this.Tipo = tipo;
        this.Cantidad = cantidad;
        this.Fecha = fecha;
        this.Hora = hora;
    }

    public int getId_producto() { return Id_producto; }
    public void setId_producto(int id_producto) { Id_producto = id_producto; }
    public String getProducto() { return Producto; }
    public void setProducto(String producto) { Producto = producto; }
    public String getTipo() { return Tipo; }
    public void setTipo(String tipo) { Tipo = tipo; }
    public int getCantidad() { return Cantidad; }
    public void setCantidad(int cantidad) { Cantidad = cantidad; }
    public String getFecha() { return Fecha; }
    public void setFecha(String fecha) { Fecha = fecha; }
    public String getHora() { return Hora; }
    public void setHora(String hora) { Hora = hora; }
}
