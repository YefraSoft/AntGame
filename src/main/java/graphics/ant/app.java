package graphics.ant;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

/**
 * Clase principal de la aplicación JavaFX.
 * Carga la vista principal desde el archivo FXML y muestra la ventana.
 */
public class app extends Application {
    /**
     * Método de inicio de la aplicación.
     * @param stage Escenario principal de JavaFX.
     * @throws IOException Si ocurre un error al cargar el archivo FXML.
     */
    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(app.class.getResource("main-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        stage.setTitle("Codigo hormiga!");
        stage.setScene(scene);
        stage.show();
    }

    /**
     * Método main para lanzar la aplicación.
     * @param args Argumentos de línea de comandos.
     */
    public static void main(String[] args) {
        launch();
    }
}