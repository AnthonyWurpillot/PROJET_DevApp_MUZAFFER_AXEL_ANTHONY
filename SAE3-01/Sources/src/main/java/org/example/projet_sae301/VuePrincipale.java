package org.example.projet_sae301;

import javafx.scene.control.Button;
import javafx.scene.layout.HBox;

public class VuePrincipale extends HBox {
    
    private ModeleDiagramme modele;

    private Button importer = new Button("Importer package");
    private Button nouvelleClasse = new Button("Nouvelle classe");
    private Button exporter = new Button("Exporter");

    public VuePrincipale(ModeleDiagramme modele) {
        this.modele = modele;
        getChildren().addAll(importer, nouvelleClasse, exporter);
    }
    
    public Button getBoutonImporter() {
        return importer;
    }

    public Button getBoutonNouvelleClasse() {
        return nouvelleClasse;
    }

    public Button getBoutonExporter() {
        return exporter;
    }


}
