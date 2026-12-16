package org.example.projet_sae301;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.scene.layout.BorderPane;
import java.io.File;
import javafx.geometry.Insets;

public class Main extends Application {

    @Override
    public void start(Stage stage) {

        ModeleDiagramme modele = new ModeleDiagramme();

        ControleurDiagramme ctrlDiag = new ControleurDiagramme(modele);
        VueConsole vueConsole = new VueConsole(modele);
        File dossier = new File("SAE3-01/Sources/target/classes");
        ctrlDiag.importerPackage(dossier.getPath());
        VueExplorateur vueExplorateur = new VueExplorateur(modele);
        VuePrincipale vuePrincipale = new VuePrincipale(modele);
        //vuePrincipale.setStyle("-fx-border-color: black;");
        VueZoneDessin vueZoneDessin = new VueZoneDessin(modele);
        BorderPane bp = new BorderPane();
        bp.setTop(vuePrincipale);
        bp.setLeft(vueExplorateur);
        bp.setCenter(vueZoneDessin);
        BorderPane.setMargin(vueZoneDessin, new Insets(0, 0, 0, 15));
        Scene scene = new Scene(bp, 1000, 600);

        stage.setTitle("Générateur de diagrammes de classes UML - SAE");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}