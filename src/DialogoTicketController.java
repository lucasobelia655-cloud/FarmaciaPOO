import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TextArea;
import javafx.stage.Stage;

public class DialogoTicketController {

    @FXML private TextArea txtContenidoTicket;
    @FXML private Button btnCerrarTicket;

    @FXML
    private void initialize() {
        btnCerrarTicket.setOnAction(e ->
            ((Stage) btnCerrarTicket.getScene().getWindow()).close());
    }

    public void setContenido(String texto) {
        txtContenidoTicket.setText(texto);
    }
}