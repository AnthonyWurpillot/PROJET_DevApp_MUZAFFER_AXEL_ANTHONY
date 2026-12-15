package org.example.projet_sae301;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;
import java.io.File;

public class Main extends Application {

    @Override
    public void start(Stage stage) {

        ModeleDiagramme modele = new ModeleDiagramme();

        ControleurDiagramme ctrlDiag = new ControleurDiagramme(modele);
        VueConsole vue = new VueConsole();
        modele.ajouterObservateur(vue);
        File dossier = new File("Sources/target/classes");
        ctrlDiag.importerPackage(dossier.getPath());
        vue.actualiser(modele);
        VueExplorateur fenetre = new VueExplorateur(modele);
        Scene scene = new Scene(fenetre, 500, 500);

        stage.setTitle("Générateur UML");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}