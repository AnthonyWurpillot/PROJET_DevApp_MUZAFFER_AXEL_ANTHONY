package org.example.projet_sae301;

import javafx.scene.control.Button;
import javafx.scene.layout.HBox;

public class VuePrincipale extends HBox implements Observateur {
    
    private ModeleDiagramme modele;
    private ControleurDiagramme controleur;

    public VuePrincipale(ModeleDiagramme modele, ControleurDiagramme controleur) {
        this.controleur = controleur;
        this.modele = modele;
        modele.ajouterObservateur(this);
        actualiser(modele);


        Button boutonImporter = new Button("Importer package");
        Button boutonNouvelleClasse = new Button("Nouvelle classe");
        Button boutonExporter = new Button("Exporter");

        // Creer une nouvelle classe
        boutonNouvelleClasse.setOnAction(event ->{ controleur.CreerNouvelleClasse();
        });

        getChildren().add(boutonImporter);
        getChildren().add(boutonNouvelleClasse);
        getChildren().add(boutonExporter);

        modele.ajouterObservateur(this);

    }
    
    @Override
    public void actualiser(Sujet s) {
    }
}
