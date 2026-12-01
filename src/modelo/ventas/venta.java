package modelo.ventas;
import modelo.ventas.DetalleVenta;
import modelo.pagos.MetodoPago;
import java.time.LocalDate;
import java.util.List;
public class Venta {
    private long folio;
    private LocalDate fecha;
    private List<DetalleVenta> detalles;
    private MetodoPago pago;
    private boolean confirmada;

    public Venta(long folio, LocalDate fecha, List<DetalleVenta> detalles, MetodoPago pago) {
        this.folio = folio;
        this.fecha = fecha;
        this.detalles = detalles;
        this.pago = pago;
        this.confirmada = false;
    }
    public long getFolio() {
        return folio;
    }
    public LocalDate getFecha() {
        return fecha;
    }
    public List<DetalleVenta> getDetalles() {
        return detalles;
    }
    public MetodoPago getPago() {
        return pago;
    }
    public void agregarDetalle(DetalleVenta detalle) {
        this.detalles.add(detalle);
    }
    public void quitarDetalle(DetalleVenta detalle) {
        this.detalles.remove(detalle);
    }
    public double getSubtotal() {
        return detalles.stream().mapToDouble(DetalleVenta::getSubtotal).sum();
    }
    public double getImpuesto() {
        return detalles.stream().mapToDouble(DetalleVenta::getImpuesto).sum();
    }
    public double getTotal() {
        return getSubtotal() + getImpuesto();
    }
    public MetodoPago confirmar(MetodoPago pago) {
        this.pago = pago;
        this.confirmada = true;
        return pago.getTipo();
    }
    
}