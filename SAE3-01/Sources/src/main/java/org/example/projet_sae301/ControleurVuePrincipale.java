package org.example.projet_sae301;

import java.io.File;

import javafx.scene.control.Alert;
import javafx.stage.DirectoryChooser;

public class ControleurVuePrincipale {

    private ModeleDiagramme modele;
    private VuePrincipale vuePrincipale;

    public ControleurVuePrincipale(ModeleDiagramme modele, VuePrincipale vuePrincipale) {
        this.modele = modele;
        this.vuePrincipale = vuePrincipale;

        vuePrincipale.getBoutonImporter().setOnAction(e -> {
            DirectoryChooser chooser = new DirectoryChooser();
            chooser.setTitle("Choisir le dossier à analyser");
            File dossier = chooser.showDialog((javafx.stage.Stage) vuePrincipale.getBoutonImporter().getScene().getWindow());
            if (dossier != null) {
                //modele.importerPackage(dossier.getPath());
                boolean succes = modele.importerPackage(dossier.getPath());
                if (!succes) {
                    Alert alert = new Alert(Alert.AlertType.ERROR);
                    alert.setTitle("Erreur d'import");
                    alert.setHeaderText("Impossible d'analyser ce dossier");
                    alert.setContentText(
                        "Sélectionnez le dossier contenant les fichiers .class compilés\n"
                        + "(par exemple : target/classes)");
                    alert.showAndWait();
                }
            }
        });
        vuePrincipale.getBoutonNouvelleClasse().setOnAction(e -> modele.ajouterNouvelleClasse("Nouvelle classe"));
        vuePrincipale.getBoutonExporter().setOnAction(e -> exporter());
    }
    
    public void exporter(){
        //TODO
    }
}
