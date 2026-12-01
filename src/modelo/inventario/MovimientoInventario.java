    package modelo.inventario;

    import modelo.inventario.TipoMovimiento;

    import java.time.LocalDate;

    public class MovimientoInventario {

        private LocalDate fecha;
        private String CodigoProducto;
        private TipoMovimiento tipo;
        private int cantidad;
        private String motivo;

        public MovimientoInventario(LocalDate fecha, String CodigoProducto, TipoMovimiento tipo, int cantidad, String motivo) {
            this.fecha = fecha;
            this.CodigoProducto = CodigoProducto;
            this.tipo = tipo;
            this.cantidad = cantidad;
            this.motivo = motivo;
        }
        public LocalDate getFecha() {
            return fecha;
        }
        public String getCodigoProducto() {
            return CodigoProducto;
        }
        public TipoMovimiento getTipo() {
            return tipo;
        }
        public int getCantidad() {
            return cantidad;
        }
        public String getMotivo() {
            return motivo;
        }
    }