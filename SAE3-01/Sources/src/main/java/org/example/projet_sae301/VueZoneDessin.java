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
        this.setStyle("-fx-background-color: white; -fx-border-color: black;");

        modele.ajouterObservateur(this);
        actualiser(modele);
    }

    @Override
    public void actualiser(Sujet s) {
        getChildren().clear();
    }
}