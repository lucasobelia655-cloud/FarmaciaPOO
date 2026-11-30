import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class App extends Application {

    @Override
    public void start(Stage stage) throws Exception {
        Parent root = FXMLLoader.load(App.class.getResource("/VentanaPrincipal.fxml"));
        stage.setScene(new Scene(root));
        stage.setTitle("Farmacia Salud ∫");
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}