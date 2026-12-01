package modelo.ventas;
import modelo.inventario.Inventario;
import java.util.List;
import modelo.ventas.RegistroVentas;
import modelo.pagos.MetodoPago;
public class FarmaciaModelo{
private Inventario inventario;
private RegistroVentas registroVentas;
private Venta ventaActual;
private List<ObservadorModelo> observadores;
private Repositorio<Producto> repoProductos;
private Repositorio<Venta> repoVentas;
private FormateadoTickets formateador;

public FarmaciaModelo(Inventario inventario, RegistroVentas registroVentas, Repositorio<Producto> repoProductos, Repositorio<Venta> repoVentas, FormateadoTickets formateador) {
    this.inventario = inventario;
    this.registroVentas = registroVentas;
    this.repoProductos = repoProductos;
    this.repoVentas = repoVentas;
    this.formateador = formateador;
    this.ventaActual = new Venta();
}
public void iniciarVenta() {
    ventaActual = new Venta();
    notificarObservadores();
}
public void agregarAlCarrito(Producto producto, int cantidad, Presentacion presentacion, RecetaMedica receta) {
    DetalleVenta detalle = new DetalleVenta(producto, cantidad, presentacion, receta);
    ventaActual.agregarDetalle(detalle);
    notificarObservadores();
}
public void quitarDelCarrito(int indice) {
    ventaActual.quitarDetalle(indice);
    notificarObservadores(MetodoPago metodoPago) {;
}
public String confirmarVenta(MetodoPago metodoPago) {
    registroVentas.registrarVenta(ventaActual);
    repoVentas.guardar(ventaActual);
    inventario.actualizarStock(ventaActual);
    String ticket = formateador.formatearTicket(ventaActual);
    iniciarVenta();
    return ticket;
}
public void cancelarVenta() {
    iniciarVenta();
}

