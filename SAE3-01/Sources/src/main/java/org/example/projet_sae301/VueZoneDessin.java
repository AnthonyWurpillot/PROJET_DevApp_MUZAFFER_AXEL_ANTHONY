package org.example.projet_sae301;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.control.Label;
import javafx.scene.layout.Pane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Line;
import javafx.scene.shape.Polygon;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class VueZoneDessin extends Pane implements Observateur {

    private ModeleDiagramme modele;
    // Associe chaque classe affichée à sa boîte graphique VBox
    private Map<ClasseUML, VBox> boitesParClasse = new HashMap<>();
    // Garde en mémoire les lignes et symboles tracés pour pouvoir les effacer avant de redessiner
    private List<Node> elementsRelations = new ArrayList<>();

    public VueZoneDessin(ModeleDiagramme modele) {
        this.modele = modele;
        this.setStyle("-fx-background-color: white;");

        modele.ajouterObservateur(this);
        actualiser(modele);
    }

    @Override
    public void actualiser(Sujet s) {
        getChildren().clear();//efface tout dans le pane
        boitesParClasse.clear();//vide la hashmap qui asso chaque ClasseUML à la VBox
        elementsRelations.clear();//vide la List<Node>

        // Parcourt les classes que l'utilisateur a placées
        for (PositionClasse position : modele.getClassesAffichees()) {

            GestionnaireAffichage affichage = position.getGestionnaireAffichage();

            ajouterClasse(
                    position.getClasse(),
                    position.getX(),
                    position.getY(),
                    affichage
            );
        }
        dessinerRelations();

    }

    // Ajoute une classe à la position (x,y) et met à jour les liens
    public void ajouterClasse(ClasseUML c, double x, double y, GestionnaireAffichage affichage) {
        // Evite d'ajouter 2 fois la même classe
        if (boitesParClasse.containsKey(c)) {
            return;
        }

        if (!affichage.isAfficherClasse()) {
            return;
        }

        VBox boite = creerBoiteUML(c);
        boite.setLayoutX(x);
        boite.setLayoutY(y);

        getChildren().add(boite);
        boite.applyCss();
        boite.layout(); // Force JavaFX à calculer la vraie largeur et hauteur
        boitesParClasse.put(c, boite); // Mémorise la boîte

        dessinerRelations(); // Met à jour les flèches automatiquement
    }


    // Trace les lignes et les symboles entre les classes actuellement affichées
    public void dessinerRelations() {
        // Supprime les anciennes lignes pour éviter les doublons
        getChildren().removeAll(elementsRelations);
        elementsRelations.clear();

        for (RelationUML rel : modele.getRelations()) {
            VBox source = boitesParClasse.get(rel.getSource());
            VBox cible = boitesParClasse.get(rel.getCible());

            if (source == null || cible == null) {
                continue;
            }

            // Vraies dimensions de chaque boîte
            double w1 = source.getWidth() > 0 ? source.getWidth() : source.prefWidth(-1);
            double h1 = source.getHeight() > 0 ? source.getHeight() : source.prefHeight(-1);
            double w2 = cible.getWidth() > 0 ? cible.getWidth() : cible.prefWidth(-1);
            double h2 = cible.getHeight() > 0 ? cible.getHeight() : cible.prefHeight(-1);

            // Vrais centres de chaque boîte
            double cx1 = source.getLayoutX() + w1 / 2;
            double cy1 = source.getLayoutY() + h1 / 2;
            double cx2 = cible.getLayoutX() + w2 / 2;
            double cy2 = cible.getLayoutY() + h2 / 2;

            // Différence entre les deux centres (dx<0:cible à droite;dx>0:à gauche/dy>0:cible en bas;dy<0:en haut)
            double dx = cx2 - cx1;
            double dy = cy2 - cy1;

            double x1, y1, x2, y2;

            // Choisit les bords qui se font face (droite/gauche ou bas/haut)
            // Si |dx| > |dy|, les bords horizontaux (droite/gauche) sont choisis
            // Sinon, les bords verticaux (bas/haut) sont choisis
            if (Math.abs(dx) > Math.abs(dy)) {
                if (dx > 0) {
                    // Cible est à droite de la source
                    x1 = source.getLayoutX() + w1;
                    y1 = cy1;
                    x2 = cible.getLayoutX();
                    y2 = cy2;
                } else {
                    // Cible est à gauche de la source
                    x1 = source.getLayoutX();
                    y1 = cy1;
                    x2 = cible.getLayoutX() + w2;
                    y2 = cy2;
                }
            } else {
                if (dy > 0) {
                    // Cible est en dessous de la source
                    x1 = cx1;
                    y1 = source.getLayoutY() + h1;
                    x2 = cx2;
                    y2 = cible.getLayoutY();
                } else {
                    // Cible est au dessus de la source
                    x1 = cx1;
                    y1 = source.getLayoutY();
                    x2 = cx2;
                    y2 = cible.getLayoutY() + h2;
                }
            }

            // 1. La ligne (du bord de la source jusqu'au bord de la cible)
            Line ligne = new Line(x1, y1, x2, y2);
            ligne.setStroke(Color.BLACK);
            ligne.setStrokeWidth(1.5);

            // Pointillé si c'est une implémentation d'interface
            if (rel.getType().equals("implementation")) {
                ligne.getStrokeDashArray().addAll(6.0, 4.0);
            }

            // Ajout de la ligne en index 0 pour qu'elle passe derrière les boîtes
            getChildren().add(0, ligne);
            elementsRelations.add(ligne);

            // 2. La pointe de flèche (collée au bord de la cible x2, y2)
            if (rel.getType().equals("heritage") || rel.getType().equals("implementation")) {
                double angle = Math.atan2(y2 - y1, x2 - x1);
                double taille = 10;

                // Les deux coins arrière du triangle
                double ax = x2 - taille * Math.cos(angle - Math.PI / 6);
                double ay = y2 - taille * Math.sin(angle - Math.PI / 6);
                double bx = x2 - taille * Math.cos(angle + Math.PI / 6);
                double by = y2 - taille * Math.sin(angle + Math.PI / 6);

                Polygon triangle = new Polygon(
                        x2, y2, // pointe collée au bord de la cible
                        ax, ay,
                        bx, by
                );
                triangle.setFill(Color.WHITE);
                triangle.setStroke(Color.BLACK);

                triangle.setManaged(false);
                getChildren().add(triangle);
                elementsRelations.add(triangle);
            } else if (rel.getType().equals("association")) {
                double angle = Math.atan2(y2 - y1, x2 - x1);
                double taille = 10;

                // Les deux bouts de la flèche ouverte (>)
                double ax = x2 - taille * Math.cos(angle - Math.PI / 6);
                double ay = y2 - taille * Math.sin(angle - Math.PI / 6);
                double bx = x2 - taille * Math.cos(angle + Math.PI / 6);
                double by = y2 - taille * Math.sin(angle + Math.PI / 6);

                Line l1 = new Line(x2, y2, ax, ay);
                Line l2 = new Line(x2, y2, bx, by);
                l1.setStroke(Color.BLACK);
                l2.setStroke(Color.BLACK);
                l1.setStrokeWidth(1.5);
                l2.setStrokeWidth(1.5);

                getChildren().addAll(l1, l2);
                elementsRelations.add(l1);
                elementsRelations.add(l2);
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