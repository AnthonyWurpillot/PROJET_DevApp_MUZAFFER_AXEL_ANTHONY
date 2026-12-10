package org.example.projet_sae301;

public class ControleurDiagramme {

    private VueConsole vue;
    private AnalyseurPackage analyseur;

    public ControleurDiagramme() {
        this.vue = new VueConsole();
        this.analyseur = new AnalyseurPackage();
    }
    
    public void importerPackage(){
        //TODO
    }

    public VueConsole getVue() {
        return vue;
    }

    public AnalyseurPackage getAnalyseur() {
        return analyseur;
    }
}
