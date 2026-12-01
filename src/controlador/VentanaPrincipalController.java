package farmacia.controlador;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.RadioButton;
import javafx.scene.control.Tab;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.ToggleButton;
import javafx.scene.control.ToggleGroup;
import javafx.scene.layout.TilePane;

public class VentanaPrincipalController {

    // Encabezado
    @FXML private Label lblCajero;
    @FXML private Button btnCerrarSesion;

    // Pestaña 1: Ventas
    @FXML private TextField txtBuscarVenta;
    @FXML private ToggleGroup grupoCategorias;
    @FXML private ToggleButton btnCatTodos;
    @FXML private ToggleButton btnCatLibre;
    @FXML private ToggleButton btnCatControlados;
    @FXML private ToggleButton btnCatCuracion;
    @FXML private TilePane contenedorProductos;

    @FXML private TableView<?> tablaTicket;
    @FXML private TableColumn<?, ?> colTicketProducto;
    @FXML private TableColumn<?, ?> colTicketPres;
    @FXML private TableColumn<?, ?> colTicketCant;
    @FXML private TableColumn<?, ?> colTicketPrecio;
    @FXML private TableColumn<?, ?> colTicketIva;
    @FXML private TableColumn<?, ?> colTicketSubtotal;

    @FXML private Button btnQuitarRenglon;
    @FXML private Button btnCancelarVenta;
    @FXML private Label lblSubtotal;
    @FXML private Label lblIva;
    @FXML private Label lblTotal;
    @FXML private ToggleGroup grupoPago;
    @FXML private RadioButton rbEfectivo;
    @FXML private RadioButton rbTarjeta;
    @FXML private Button btnCobrar;

    // Pestaña 2: Inventario
    @FXML private TextField txtBuscarInventario;
    @FXML private Button btnNuevoProducto;
    @FXML private Button btnReponerStock;
    @FXML private Button btnVerCaducados;
    @FXML private Button btnEditarProducto;
    @FXML private Button btnBajaProducto;

    @FXML private TableView<?> tablaInventario;
    @FXML private TableColumn<?, ?> colInvCodigo;
    @FXML private TableColumn<?, ?> colInvNombre;
    @FXML private TableColumn<?, ?> colInvCategoria;
    @FXML private TableColumn<?, ?> colInvPrecio;
    @FXML private TableColumn<?, ?> colInvStock;
    @FXML private TableColumn<?, ?> colInvLote;
    @FXML private TableColumn<?, ?> colInvCaducidad;

    // Pestaña 3: Corte de Caja
    @FXML private Label lblTotalRecaudado;
    @FXML private Label lblEfectivoTarjeta;
    @FXML private Label lblCantidadVentas;
    @FXML private TextField txtBuscarFolio;
    @FXML private DatePicker dpFechaVenta;
    @FXML private Button btnBuscarCorte;
    @FXML private Button btnRealizarCorte;

    @FXML private TableView<?> tablaVentasDia;
    @FXML private TableColumn<?, ?> colVentaFolio;
    @FXML private TableColumn<?, ?> colVentaHora;
    @FXML private TableColumn<?, ?> colVentaMetodo;
    @FXML private TableColumn<?, ?> colVentaSubtotal;
    @FXML private TableColumn<?, ?> colVentaIva;
    @FXML private TableColumn<?, ?> colVentaTotal;

    // Pestaña 4: Movimientos
    @FXML private Tab tabMovimientos;
    @FXML private TextField txtBuscarMovimiento;
    @FXML private ComboBox<String> cmbFiltroTipoMov;
    @FXML private TableView<?> tablaMovimientos;
    @FXML private TableColumn<?, ?> colMovFecha;
    @FXML private TableColumn<?, ?> colMovTipo;
    @FXML private TableColumn<?, ?> colMovProducto;
    @FXML private TableColumn<?, ?> colMovCantidad;
    @FXML private TableColumn<?, ?> colMovMotivo;

    @FXML
    public void initialize() {
        tablaTicket.setPlaceholder(new Label("Aún no hay productos en el ticket"));
        tablaInventario.setPlaceholder(new Label("No hay productos registrados en el inventario"));
        tablaVentasDia.setPlaceholder(new Label("Aún no se registran ventas en esta jornada"));
        tablaMovimientos.setPlaceholder(new Label("No hay movimientos registrados en el historial"));

        grupoCategorias.selectedToggleProperty().addListener((obs, anterior, nuevo) -> {
            if (nuevo == null && anterior != null) {
                anterior.setSelected(true);
            }
        });

        cmbFiltroTipoMov.getItems().addAll("Todos", "ENTRADA", "SALIDA", "AJUSTE");
        cmbFiltroTipoMov.setValue("Todos");
    }
}