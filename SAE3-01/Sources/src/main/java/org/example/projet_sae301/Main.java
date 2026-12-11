package org.example.projet_sae301;

import java.io.File;

public class Main{
    public static void main(String[] args){
        
        ModeleDiagramme modele = new ModeleDiagramme();
        ControleurDiagramme CtrlDiag = new ControleurDiagramme(modele);
        VueConsole vue = new VueConsole();

        modele.ajouterObservateur(vue);
        CtrlDiag.importerPackage("SAE3-01/Sources/target/classes");
        vue.actualiser(modele);
    }
}
