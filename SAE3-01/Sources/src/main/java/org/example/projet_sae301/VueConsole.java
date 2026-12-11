package org.example.projet_sae301;

public class VueConsole implements Observateur {

    private ModeleDiagramme modele;
    
    public VueConsole() {
        //Rien car pas de JavaFX pour l'instant
    }
    
    @Override
    public void actualiser(Sujet s) {
        ModeleDiagramme modele = (ModeleDiagramme) s;
        System.out.println("===== CLASSES DU DIAGRAMME =====");

        for (ClasseUML classe : modele.getClasses()) {
            System.out.println(classe.getNom());
        }
    }
}
