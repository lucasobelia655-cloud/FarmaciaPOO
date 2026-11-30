import java.util.Locale;

public class LineaVenta {
    private final String codigo;
    private final String nombre;
    private final String presentacion;
    private final double precio;    // precio unitario sin IVA
    private final double tasaIva;   // 0.16 o 0.0
    private int cantidad = 1;

    public LineaVenta(String codigo, String nombre, String presentacion,
                      double precio, double tasaIva) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.presentacion = presentacion;
        this.precio = precio;
        this.tasaIva = tasaIva;
    }

    public String getCodigo() { return codigo; }
    public String getNombre() { return nombre; }
    public String getPresentacion() { return presentacion; }
    public int getCantidad() { return cantidad; }
    public void sumarUno() { cantidad++; }
    public double getSubtotal() { return precio * cantidad; }
    public double getIva() { return getSubtotal() * tasaIva; }

    public static String dinero(double valor) {
        return String.format(Locale.US, "$%.2f", valor);
    }
}