package org.example.projet_sae301;

import javafx.geometry.Insets;
import javafx.scene.control.Label;
import javafx.scene.control.Separator;
import javafx.scene.layout.Pane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Line;

import java.util.HashMap;
import java.util.Map;

public class VueZoneDessin extends Pane implements Observateur {

    private ModeleDiagramme modele;

    public VueZoneDessin(ModeleDiagramme modele) {
        this.modele = modele;

        modele.ajouterObservateur(this);
        actualiser(modele);
    }

    @Override
    public void actualiser(Sujet s) {
        getChildren().clear();

        double x = 20;
        double y = 20;

        for (ClasseUML classe : modele.getClasses()) {
            // 1. Création de la boîte pour une classe
            VBox boite = new VBox(5);
            boite.setPadding(new Insets(10));
            boite.setStyle("-fx-border-color: black;");
            // Positionnement dans le Pane
            boite.setLayoutX(x);
            boite.setLayoutY(y);
            x += 250;
            // Nom de la classe
            String nom = classe.getNom();
            nom = nom.substring(nom.lastIndexOf(".") + 1);
            boite.getChildren().add(new Label(nom));
            // Ajout de la boîte à la zone de dessin
            getChildren().add(boite);

        }
    }
}
