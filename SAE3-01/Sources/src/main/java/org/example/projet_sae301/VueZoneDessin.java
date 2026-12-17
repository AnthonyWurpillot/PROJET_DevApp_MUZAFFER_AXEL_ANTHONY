package org.example.projet_sae301;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.layout.Pane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Line;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class VueZoneDessin extends Pane implements Observateur {

    private ModeleDiagramme modele;
    // Associe chaque classe affichée à sa boîte graphique VBox
    private Map<ClasseUML, VBox> boitesParClasse = new HashMap<>();
    // Garde en mémoire les lignes tracées pour pouvoir les effacer avant de redessiner
    private  List<Line> lignesAffichees = new ArrayList<>();

    public VueZoneDessin(ModeleDiagramme modele) {
        this.modele = modele;
        this.setStyle("-fx-background-color: white;");

        modele.ajouterObservateur(this);
        actualiser(modele);
    }

    @Override
    public void actualiser(Sujet s) {
        getChildren().clear();
        boitesParClasse.clear();
        lignesAffichees.clear();

        // Parcourt les classes que l'utilisateur a placées
        for (ClasseUML classe : modele.getClassesAffichees()) {

            VBox boite = creerBoiteUML(classe);

            // Récupère les coordonnées enregistrées dans le modèle
            boite.setLayoutX(classe.getPositionX());
            boite.setLayoutY(classe.getPositionY());

            getChildren().add(boite);

            // Mémorise la boîte graphique associée à la classe
            boitesParClasse.put(classe, boite);
        }

        // Dessine les relations après avoir créé toutes les boîtes
        dessinerRelations();
    }

    //Ajoute uen classe a la position (x,y) et met a jour les liens
    public void ajouterClasse(ClasseUML c, double x, double y) {
        //Evite d'ajouter 2 fois la mm classe
        if (boitesParClasse.containsKey(c)) {
            return;
        }

        VBox boite = creerBoiteUML(c);
        boite.setLayoutX(x);
        boite.setLayoutY(y);

        getChildren().add(boite);
        boitesParClasse.put(c, boite); // Memorise la boite

        dessinerRelations(); //Met a jour les fleches auto

    }

    //trace les lignes entre les classes actuellement affichees
    public void dessinerRelations() {
        //supprime les anciennes lignes pour eviter les doublons
        getChildren().removeAll(lignesAffichees);
        lignesAffichees.clear();

        for (RelationUML rel : modele.getRelations()) {
            VBox source = boitesParClasse.get(rel.getSource());
            VBox cible = boitesParClasse.get(rel.getCible());

            //Si l'une des deux classes n'est pas encore affichée, on passe
            if (source == null || cible == null ) {
                continue;
            }

            //Centre approximatif de chaque boite
            double x1 = source.getLayoutX() + 90;
            double y1 = source.getLayoutY() + 60;
            double x2 = cible.getLayoutX() + 90;
            double y2 = cible.getLayoutY() + 60;

            Line ligne = new Line(x1, y1, x2, y2);
            ligne.setStroke(Color.BLACK);
            ligne.setStrokeWidth(1.5);

            //Pointillé si c'est une implementation d'interface
            if (rel.getType().equals("implementation")) {
                ligne.getStrokeDashArray().addAll(6.0, 4.0);
            }

            //Ajout de la ligne en index 0 pour qu'elle passe derriere les boites
            getChildren().add(0, ligne);
            lignesAffichees.add(ligne);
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