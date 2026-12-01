package modelo.inventario;

public class TipoMovimiento {
    public static final TipoMovimiento ENTRADA = new TipoMovimiento("ENTRADA");
    public static final TipoMovimiento SALIDA = new TipoMovimiento("SALIDA");

    private String nombre;

    private TipoMovimiento(String nombre) {
        this.nombre = nombre;
    }

    public String getNombre() {
        return nombre;
    }
}