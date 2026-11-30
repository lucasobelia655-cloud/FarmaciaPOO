import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Optional;

import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.TilePane;
import javafx.scene.layout.VBox;
import javafx.stage.Modality;
import javafx.stage.Stage;

public class VentanaPrincipalController {

    // Datos de prueba. Después se cambian por RepositorioProductos.
    private record ProductoDemo(String codigo, String nombre, String presentacion,
                                double precio, double tasaIva, String categoria) {}

    private final List<ProductoDemo> catalogo = List.of(
        new ProductoDemo("7501", "Paracetamol 500 mg", "Caja 20", 45.00, 0.0, "Venta Libre"),
        new ProductoDemo("7502", "Ibuprofeno 400 mg", "Caja 10", 38.50, 0.0, "Venta Libre"),
        new ProductoDemo("7503", "Amoxicilina 500 mg", "Caja 12", 120.00, 0.0, "Controlados / Antibióticos"),
        new ProductoDemo("7504", "Alcohol 70%", "250 ml", 32.00, 0.16, "Curación e Higiene"),
        new ProductoDemo("7505", "Gasas estériles", "Paq. 10", 25.00, 0.16, "Curación e Higiene")
    );

    @FXML private TextField txtBuscarVenta;
    @FXML private TilePane contenedorProductos;
    @FXML private TableView<LineaVenta> tablaTicket;
    @FXML private Label lblSubtotal, lblIva, lblTotal;
    @FXML private RadioButton rbTarjeta;

    private final ObservableList<LineaVenta> ticket = FXCollections.observableArrayList();
    private String categoriaActual = "Todos";
    private static int siguienteFolio = 1;

    @FXML
    private void initialize() {
        configurarColumnas();
        tablaTicket.setItems(ticket);
        txtBuscarVenta.textProperty().addListener((obs, viejo, nuevo) -> mostrarProductos());
        mostrarProductos();
        actualizarTotales();
    }

    @SuppressWarnings("unchecked")
    private void configurarColumnas() {
        var cols = tablaTicket.getColumns();
        ((TableColumn<LineaVenta, String>) cols.get(0)).setCellValueFactory(
            d -> new SimpleStringProperty(d.getValue().getNombre()));
        ((TableColumn<LineaVenta, String>) cols.get(1)).setCellValueFactory(
            d -> new SimpleStringProperty(d.getValue().getPresentacion()));
        ((TableColumn<LineaVenta, String>) cols.get(2)).setCellValueFactory(
            d -> new SimpleStringProperty(String.valueOf(d.getValue().getCantidad())));
        ((TableColumn<LineaVenta, String>) cols.get(3)).setCellValueFactory(
            d -> new SimpleStringProperty(LineaVenta.dinero(d.getValue().getIva())));
        ((TableColumn<LineaVenta, String>) cols.get(4)).setCellValueFactory(
            d -> new SimpleStringProperty(LineaVenta.dinero(d.getValue().getSubtotal())));
    }

    // ---------- Catálogo ----------

    private void mostrarProductos() {
        contenedorProductos.getChildren().clear();
        String texto = txtBuscarVenta.getText().trim().toLowerCase();
        for (ProductoDemo p : catalogo) {
            boolean categoriaOk = categoriaActual.equals("Todos") || p.categoria().equals(categoriaActual);
            boolean textoOk = texto.isEmpty()
                    || p.nombre().toLowerCase().contains(texto)
                    || p.codigo().toLowerCase().contains(texto);
            if (categoriaOk && textoOk) {
                contenedorProductos.getChildren().add(crearTarjeta(p));
            }
        }
    }

    private VBox crearTarjeta(ProductoDemo p) {
        Label nombre = new Label(p.nombre());
        nombre.setStyle("-fx-font-weight: bold; -fx-text-fill: #831843;");
        Label detalle = new Label(p.presentacion() + "  •  " + LineaVenta.dinero(p.precio()));
        Button agregar = new Button("Agregar");
        agregar.getStyleClass().add("btn-categoria");
        agregar.setOnAction(e -> agregarAlTicket(p));

        VBox tarjeta = new VBox(6, nombre, detalle, agregar);
        tarjeta.getStyleClass().add("card");
        tarjeta.setPrefWidth(190);
        return tarjeta;
    }

    @FXML
    private void filtrarCategoria(ActionEvent e) {
        categoriaActual = ((Button) e.getSource()).getText();
        mostrarProductos();
    }

    // ---------- Ticket ----------

    private void agregarAlTicket(ProductoDemo p) {
        for (LineaVenta l : ticket) {
            if (l.getCodigo().equals(p.codigo())) {
                l.sumarUno();
                tablaTicket.refresh();
                actualizarTotales();
                return;
            }
        }
        ticket.add(new LineaVenta(p.codigo(), p.nombre(), p.presentacion(), p.precio(), p.tasaIva()));
        actualizarTotales();
    }

    @FXML
    private void quitarRenglon() {
        LineaVenta seleccionado = tablaTicket.getSelectionModel().getSelectedItem();
        if (seleccionado == null) {
            alerta(Alert.AlertType.INFORMATION, "Selecciona un renglón del ticket.");
            return;
        }
        ticket.remove(seleccionado);
        actualizarTotales();
    }

    @FXML
    private void cancelarVenta() {
        if (ticket.isEmpty()) return;
        Alert a = new Alert(Alert.AlertType.CONFIRMATION, "¿Cancelar la venta actual?",
                ButtonType.YES, ButtonType.NO);
        a.setHeaderText(null);
        Optional<ButtonType> r = a.showAndWait();
        if (r.isPresent() && r.get() == ButtonType.YES) {
            ticket.clear();
            actualizarTotales();
        }
    }

    private double subtotal() { return ticket.stream().mapToDouble(LineaVenta::getSubtotal).sum(); }
    private double iva() { return ticket.stream().mapToDouble(LineaVenta::getIva).sum(); }

    private void actualizarTotales() {
        lblSubtotal.setText(LineaVenta.dinero(subtotal()));
        lblIva.setText(LineaVenta.dinero(iva()));
        lblTotal.setText(LineaVenta.dinero(subtotal() + iva()));
    }

    // ---------- Cobro y comprobante ----------

    @FXML
    private void cobrar() {
        if (ticket.isEmpty()) {
            alerta(Alert.AlertType.WARNING, "Agrega al menos un producto antes de cobrar.");
            return;
        }
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/DialogoCobro.fxml"));
            Parent root = loader.load();
            DialogoCobroController cobro = loader.getController();
            cobro.setDatos(subtotal() + iva(), rbTarjeta.isSelected());
            abrirDialogo(root, "Cobro");

            if (cobro.isConfirmado()) {
                String textoTicket = armarTicket(cobro);
                ticket.clear();
                actualizarTotales();
                mostrarTicket(textoTicket);
            }
        } catch (IOException ex) {
            ex.printStackTrace();
            alerta(Alert.AlertType.ERROR, "No se pudo abrir el cobro: " + ex.getMessage());
        }
    }

    private void mostrarTicket(String contenido) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/DialogoTicket.fxml"));
            Parent root = loader.load();
            DialogoTicketController ctrl = loader.getController();
            ctrl.setContenido(contenido);
            abrirDialogo(root, "Comprobante");
        } catch (IOException ex) {
            ex.printStackTrace();
            alerta(Alert.AlertType.ERROR, "No se pudo abrir el comprobante: " + ex.getMessage());
        }
    }

    private String armarTicket(DialogoCobroController cobro) {
        StringBuilder sb = new StringBuilder();
        sb.append("        FARMACIA SALUD ∫\n");
        sb.append("Folio: ").append(String.format("%05d", siguienteFolio++)).append("\n");
        sb.append(LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm"))).append("\n");
        sb.append("--------------------------------\n");
        for (LineaVenta l : ticket) {
            sb.append(String.format("%-16.16s %3d %10s\n",
                    l.getNombre(), l.getCantidad(), LineaVenta.dinero(l.getSubtotal())));
        }
        sb.append("--------------------------------\n");
        sb.append(String.format("%-20s %10s\n", "Subtotal:", LineaVenta.dinero(subtotal())));
        sb.append(String.format("%-20s %10s\n", "IVA:", LineaVenta.dinero(iva())));
        sb.append(String.format("%-20s %10s\n", "TOTAL:", LineaVenta.dinero(subtotal() + iva())));
        sb.append("--------------------------------\n");
        sb.append("Pago: ").append(cobro.getDescripcionPago()).append("\n");
        if (!cobro.isTarjeta()) {
            sb.append(String.format("%-20s %10s\n", "Recibido:", LineaVenta.dinero(cobro.getMontoRecibido())));
            sb.append(String.format("%-20s %10s\n", "Cambio:", LineaVenta.dinero(cobro.getCambio())));
        }
        sb.append("\n     ¡Gracias por su compra!\n");
        return sb.toString();
    }

    // ---------- Utilidades ----------

    private void abrirDialogo(Parent root, String titulo) {
        Stage dialogo = new Stage();
        dialogo.initOwner(tablaTicket.getScene().getWindow());
        dialogo.initModality(Modality.APPLICATION_MODAL); // bloquea la ventana de atrás
        dialogo.setTitle(titulo);
        dialogo.setResizable(false);
        dialogo.setScene(new Scene(root));
        dialogo.showAndWait();
    }

    private void alerta(Alert.AlertType tipo, String mensaje) {
        Alert a = new Alert(tipo, mensaje);
        a.setHeaderText(null);
        a.showAndWait();
    }
}