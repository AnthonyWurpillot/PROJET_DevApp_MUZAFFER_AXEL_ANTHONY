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

        File dossier = new File("SAE3-01/Sources/target/classes");

        ModeleDiagramme modele = new ModeleDiagramme();

        VueConsole vueConsole = new VueConsole(modele);
        VueExplorateur vueExplorateur = new VueExplorateur(modele);
        VuePrincipale vuePrincipale = new VuePrincipale(modele);
        VueZoneDessin vueZoneDessin = new VueZoneDessin(modele);
        
        ControleurVuePrincipale ctrlVuePrincipale = new ControleurVuePrincipale(modele,vuePrincipale);
        ControleurExplorateur ctrlExplorateur =
                new ControleurExplorateur(modele, vueExplorateur);

        ControleurZoneDessin ctrlZoneDessin =
                new ControleurZoneDessin(modele, vueZoneDessin);

        modele.importerPackage(dossier.getPath());

        BorderPane bp = new BorderPane();
        bp.setTop(vuePrincipale);
        bp.setLeft(vueExplorateur);
        bp.setCenter(vueZoneDessin);
        BorderPane.setMargin(vueZoneDessin, new Insets(0, 0, 0, 15));
        Scene scene = new Scene(bp, 1000, 600);
        stage.setTitle("Générateur de diagrammes de classes UML - SAE");
        stage.setScene(scene);
        stage.show();
        vueZoneDessin.dessinerRelations(); //a ce moment la, toutes les VBox ont leur vrai taille
    }

    public static void main(String[] args) {
        launch(args);
    }
}