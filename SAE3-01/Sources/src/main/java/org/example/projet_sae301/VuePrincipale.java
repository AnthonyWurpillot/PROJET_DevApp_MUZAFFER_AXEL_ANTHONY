package org.example.projet_sae301;

import javafx.scene.control.Button;
import javafx.scene.layout.HBox;

public class VuePrincipale extends HBox implements Observateur {
    
    ModeleDiagramme modele;
    
    public VuePrincipale(ModeleDiagramme modele) {
        this.modele = modele;
        modele.ajouterObservateur(this);
        actualiser(modele);
    }
    
    @Override
    public void actualiser(Sujet s) {
        getChildren().add(new Button("Importer package"));
        getChildren().add(new Button("Nouvelle classe"));
        getChildren().add(new Button("Exporter"));
    }
}
