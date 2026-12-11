package org.example.projet_sae301;

import java.io.File;

public class Main {

    public static void main(String[] args) {

        ModeleDiagramme modele = new ModeleDiagramme();
        ControleurDiagramme CtrlDiag = new ControleurDiagramme(modele);
        VueConsole vue = new VueConsole();

        modele.ajouterObservateur(vue);
        File dossier = new File("Sources/target/classes");
        
        CtrlDiag.importerPackage(dossier.getPath());

        vue.actualiser(modele);
    }
}
