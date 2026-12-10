package org.example.projet_sae301;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.stage.Stage;
public class HelloApplication extends Application {
    @Override public void start(Stage stage) {
        stage.setTitle("SAE 3.01");
        stage.setScene(new Scene(new Label("JavaFX fonctionne !"), 420, 180));
        stage.show();
    }
    public static void main(String[] args) { launch(args); }
}
