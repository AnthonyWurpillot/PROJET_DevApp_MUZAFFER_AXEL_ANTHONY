package org.example.projet_sae301;

import java.util.ArrayList;

public class ControleurDiagramme {

    private ModeleDiagramme modele;
    private AnalyseurPackage analyseur;

    public ControleurDiagramme(ModeleDiagramme modele) {
        this.modele = modele;
        this.analyseur = new AnalyseurPackage(modele);
    }
    
    public void importerPackage(String path) {
        analyseur.analyserPackage(path);
    }

    public AnalyseurPackage getAnalyseur() {
        return analyseur;
    }

    public void CreerNouvelleClasse(){
        ClasseUML nouvelleClasse = new ClasseUML(
                "Nouvelle classe",
                "",
                "classe",
                new ArrayList<MembreUML>()
        );

        modele.ajouterClasse(nouvelleClasse);

    }
}
