package Trabajo.arriendoaustral.Arranque;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class HelloApplication extends Application {

    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(
                HelloApplication.class.getResource(
                        "/Trabajo/interfaz_principal.fxml"
                )
        );

        Scene scene = new Scene(fxmlLoader.load(), 1050, 720);

        stage.setTitle("ArriendoAustral");
        stage.setScene(scene);
        stage.show();
    }
}