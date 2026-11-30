
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class DialogoCobroController {

    @FXML private Label lblTotalCobrar, lblCambio;
    @FXML private VBox panelEfectivo, panelTarjeta;
    @FXML private TextField txtMontoRecibido, txtUltimosDigitos, txtAutorizacion;
    @FXML private Button btnCancelarCobro, btnFinalizarVenta;

    private double total;
    private boolean tarjeta;
    private boolean confirmado = false;
    private double montoRecibido;
    private double cambio;

    @FXML
    private void initialize() {
        btnCancelarCobro.setOnAction(e -> cerrar());
        btnFinalizarVenta.setOnAction(e -> finalizar());
        txtMontoRecibido.textProperty().addListener((obs, viejo, nuevo) -> calcularCambio());
    }

    // La ventana principal llama a este método antes de mostrar el diálogo
    public void setDatos(double total, boolean pagoConTarjeta) {
        this.total = Math.round(total * 100) / 100.0;
        this.tarjeta = pagoConTarjeta;
        lblTotalCobrar.setText(LineaVenta.dinero(this.total));
        panelEfectivo.setVisible(!tarjeta);
        panelEfectivo.setManaged(!tarjeta);
        panelTarjeta.setVisible(tarjeta);
        panelTarjeta.setManaged(tarjeta);
    }

    private Double leerMonto() {
        try {
            double v = Double.parseDouble(
                txtMontoRecibido.getText().replace("$", "").replace(",", "").trim());
            return Math.round(v * 100) / 100.0;
        } catch (NumberFormatException ex) {
            return null;
        }
    }

    private void calcularCambio() {
        Double recibido = leerMonto();
        if (recibido == null || recibido < total) {
            lblCambio.setText(LineaVenta.dinero(0));
        } else {
            lblCambio.setText(LineaVenta.dinero(recibido - total));
        }
    }

    private void finalizar() {
        if (tarjeta) {
            if (!txtUltimosDigitos.getText().trim().matches("\\d{4}")) {
                alerta("Escribe exactamente los últimos 4 dígitos de la tarjeta.");
                return;
            }
            if (txtAutorizacion.getText().trim().isEmpty()) {
                alerta("Escribe el número de autorización.");
                return;
            }
            montoRecibido = total;
            cambio = 0;
        } else {
            Double recibido = leerMonto();
            if (recibido == null || recibido < total) {
                alerta("El monto recibido no es válido o es menor al total.");
                return;
            }
            montoRecibido = recibido;
            cambio = recibido - total;
        }
        confirmado = true;
        cerrar();
    }

    public boolean isConfirmado() { return confirmado; }
    public boolean isTarjeta() { return tarjeta; }
    public double getMontoRecibido() { return montoRecibido; }
    public double getCambio() { return cambio; }

    public String getDescripcionPago() {
        if (!tarjeta) return "Efectivo";
        return "Tarjeta ****" + txtUltimosDigitos.getText().trim()
                + " Aut. " + txtAutorizacion.getText().trim();
    }

    private void cerrar() {
        ((Stage) btnCancelarCobro.getScene().getWindow()).close();
    }

    private void alerta(String mensaje) {
        Alert a = new Alert(Alert.AlertType.WARNING, mensaje);
        a.setHeaderText(null);
        a.showAndWait();
    }
}