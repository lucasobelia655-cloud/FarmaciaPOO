package modelo.ventas;

import modelo.productos.Producto;
import modelo.productos.Presentacion;
import modelo.vista.RecetaMedica;
public class DetalleVenta{
    private Producto  producto;
    private int cantidad;
    private Presentacion presentacion;
    private RecetaMedica receta;

    public DetalleVenta(Producto producto, int cantidad, Presentacion presentacion, RecetaMedica receta) {
        this.producto = producto;
        this.cantidad = cantidad;
        this.presentacion = presentacion;
        this.receta = receta;
    
    }
    
    public Producto getProducto() {
        return producto;
    }

    public int getCantidad() {
        return cantidad;
    }

    public Presentacion getPresentacion() {
        return presentacion;
    }

    public RecetaMedica getReceta() {
        return receta;
    }
    public int getUnidadesADescontar() {
        return 
    }
    public double getSubtotal() {
        return producto.getPrecio() * cantidad;
    }
    public double getImpuesto() {
        return producto.getImpuesto().calcular(getSubtotal());
    }
    public double getTotal() {
        return getSubtotal() + getImpuesto();
    }

}