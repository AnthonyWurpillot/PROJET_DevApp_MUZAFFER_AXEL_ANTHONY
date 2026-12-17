package org.example.projet_sae301;

public class ControleurZoneDessin {

    private ModeleDiagramme modele;
    private VueZoneDessin vueZoneDessin;

    public ControleurZoneDessin(ModeleDiagramme modele, VueZoneDessin vueZoneDessin) {
        this.modele = modele;
        this.vueZoneDessin = vueZoneDessin;

        vueZoneDessin.setOnMouseClicked(e -> {

            ClasseUML classe = modele.getClasseSelectionnee();

            if (classe != null) {
                modele.placerClasseDiagramme(classe, e.getX(), e.getY());
                modele.setClasseSelectionnee(null);
            }
        });
    }
}
