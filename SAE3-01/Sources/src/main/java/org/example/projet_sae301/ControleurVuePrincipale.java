package org.example.projet_sae301;

public class ControleurVuePrincipale {

    private ModeleDiagramme modele;
    private VuePrincipale vuePrincipale;

    public ControleurVuePrincipale(ModeleDiagramme modele, VuePrincipale vuePrincipale) {
        this.modele = modele;
        this.vuePrincipale = vuePrincipale;

        vuePrincipale.getBoutonImporter().setOnAction(e -> modele.importerPackage(""));
        vuePrincipale.getBoutonNouvelleClasse().setOnAction(e -> modele.ajouterNouvelleClasse("Nouvelle classe"));
        vuePrincipale.getBoutonExporter().setOnAction(e -> exporter());
    }
    
    public void exporter(){
        //TODO
    }
}
