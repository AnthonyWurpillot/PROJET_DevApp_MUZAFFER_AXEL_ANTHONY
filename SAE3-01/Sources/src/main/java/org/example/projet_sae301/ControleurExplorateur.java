package org.example.projet_sae301;

public class ControleurExplorateur {

    private ModeleDiagramme modele;
    private VueExplorateur vueExplorateur;

    public ControleurExplorateur(ModeleDiagramme modele, VueExplorateur vueExplorateur) {
        this.modele = modele;
        this.vueExplorateur = vueExplorateur;

        vueExplorateur.getListeClasses().setOnMouseClicked(e -> {
            ClasseUML classe = vueExplorateur.getClasseSelectionnee();
            modele.setClasseSelectionnee(classe);
        });
    }
}