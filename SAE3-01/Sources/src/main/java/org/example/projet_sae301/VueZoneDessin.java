package org.example.projet_sae301;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.layout.Pane;
import javafx.scene.layout.VBox;

public class VueZoneDessin extends Pane implements Observateur {

    private ModeleDiagramme modele;

    public VueZoneDessin(ModeleDiagramme modele) {
        this.modele = modele;
        this.setStyle("-fx-background-color: white;");

        modele.ajouterObservateur(this);
        actualiser(modele);
    }

    @Override
    public void actualiser(Sujet s) {
        getChildren().clear(); // Efface l'ancien dessin

        if (!modele.getClasses().isEmpty()) {
            // Crée et place la boîte UML de la classe choisie
            if(modele.getClasses().size()>10){
                VBox boite = creerBoiteUML(modele.getClasses().get(7));
                VBox boite1 = creerBoiteUML(modele.getClasses().get(10));
                boite.setLayoutX(50);
                boite.setLayoutY(50);
                boite1.setLayoutX(400);
                boite1.setLayoutY(400);
                getChildren().addAll(boite, boite1);
            }
        }
    }

    public VBox creerBoiteUML(ClasseUML classe) {
        // Boîte principale avec contour noir
        VBox boite = new VBox();
        boite.setStyle("-fx-background-color: white; -fx-border-color: black;");

        // 1. Haut de la boîte : nom de la classe (centré + trait en bas)
        VBox boxTitre = new VBox(3);
        boxTitre.setAlignment(Pos.CENTER);
        boxTitre.setPadding(new Insets(8));
        boxTitre.setStyle("-fx-border-color: black; -fx-border-width: 0 0 1 0;");

        if (!classe.getType().equals("classe")) {
            boxTitre.getChildren().add(new Label("<<" + classe.getType() + ">>"));
        }

        String nomCourt = classe.getNom().substring(classe.getNom().lastIndexOf(".") + 1);
        Label titre = new Label(nomCourt);
        titre.setStyle("-fx-font-weight: bold;");
        boxTitre.getChildren().add(titre);

        // 2. Milieu de la boîte : attributs (trait en bas)
        VBox boxAttributs = new VBox(3);
        boxAttributs.setPadding(new Insets(8));
        boxAttributs.setStyle("-fx-border-color: black; -fx-border-width: 0 0 1 0;");

        // 3. Bas de la boîte : méthodes
        VBox boxMethodes = new VBox(3);
        boxMethodes.setPadding(new Insets(8));

        // Remplit les attributs et les méthodes
        for (MembreUML m : classe.getMembres()) {
            if (m instanceof AttributUML attr) {
                String type = attr.getType().substring(attr.getType().lastIndexOf(".") + 1);
                boxAttributs.getChildren().add(new Label(attr.getVisibilite() + " " + attr.getNom() + " : " + type));
            } else if (m instanceof MethodeUML meth) {
                String retour = meth.getTypeRetour().substring(meth.getTypeRetour().lastIndexOf(".") + 1);
                boxMethodes.getChildren().add(new Label(meth.getVisibilite() + " " + meth.getNom() + "() : " + retour));
            }
        }

        // Assemble les 3 parties dans la boîte
        boite.getChildren().addAll(boxTitre, boxAttributs, boxMethodes);
        return boite;
    }
}