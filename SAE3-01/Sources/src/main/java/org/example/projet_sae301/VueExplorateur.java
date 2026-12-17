package org.example.projet_sae301;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;
import javafx.scene.layout.Priority;


public class VueExplorateur extends VBox implements Observateur  {

    private ModeleDiagramme modele;
    private ListView<String> listeClasses;
    private Label messageVide;
    public VueExplorateur(ModeleDiagramme modele){
        this.modele = modele;
        listeClasses = new ListView<>();
        messageVide = new Label("Aucune classe importéé");
        getChildren().add(new Label("Classes"));
        getChildren().add(listeClasses);
        getChildren().add(messageVide);

        //mise en page
        VBox.setVgrow(listeClasses, Priority.ALWAYS);
        listeClasses.setMaxWidth(Double.MAX_VALUE);

        modele.ajouterObservateur(this);
        actualiser(modele);
    }

    public ClasseUML getClasseSelectionnee() {
        int index = listeClasses.getSelectionModel().getSelectedIndex();

        if (index == -1) {
            return null;
        }

        return modele.getClasses().get(index);
    }

    public ListView<String> getListeClasses() {
        return listeClasses;
    }

    @Override
    public void actualiser(Sujet s) {
        listeClasses.getItems().clear();

        for (ClasseUML classe : modele.getClasses()) {

            String type = classe.getType();
            String prefixe = "";

            if (type.equals("interface")) {
                prefixe = "<I>";
            } else if (type.equals("abstraite")) {
                prefixe = "<A>";
            } else {
                prefixe = "<C>";
            }

            String nom = classe.getNom();
            nom = nom.substring(nom.lastIndexOf(".") + 1);

            listeClasses.getItems().add(prefixe + "  " + nom);
        }


        if (listeClasses.getItems().isEmpty()){
            messageVide.setVisible(true);
        } else {
            messageVide.setVisible(false);
        }

    }
}
