package modelo.pagos;

public class PagoEfectivo{
    private double montoRecibido;

    public double getMontoRecibido() {
        return montoRecibido;
    }
    public void setMontoRecibido(double montoRecibido) {
        this.montoRecibido = montoRecibido;
    }
    public double calcularCambio(double total) {
        return montoRecibido - total;
    }
    public double procesar(double total) {
        if (montoRecibido < total) {
            throw new IllegalArgumentException("Monto recibido insuficiente.");
        }
        return calcularCambio(total);
    }
    public String getNombre(){
        return getNombre();
    }

}