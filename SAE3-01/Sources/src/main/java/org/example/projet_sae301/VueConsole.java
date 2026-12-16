package org.example.projet_sae301;

public class VueConsole implements Observateur {
    
    public VueConsole(ModeleDiagramme modele) {
        //Rien car pas de JavaFX pour l'instant
        modele.ajouterObservateur(this);
        actualiser(modele);
    }
    
    @Override
    public void actualiser(Sujet s) {
        ModeleDiagramme modele = (ModeleDiagramme) s;
        System.out.println("===== CLASSES DU DIAGRAMME =====");

        for (ClasseUML classe : modele.getClasses()) {
            System.out.println(classe.getNom());

            for (MembreUML membre : classe.getMembres()) {
                if (membre instanceof AttributUML attribut) {
                    System.out.println("  " + attribut.getVisibilite() + " " + attribut.getType() + " " + attribut.getNom());
                }
                if (membre instanceof ConstructeurUML constructeur) {
                    System.out.println("  " + constructeur.getVisibilite() + " " + constructeur.getNom());
                }
                if (membre instanceof MethodeUML methode) {
                    System.out.println("  " + methode.getVisibilite() + " " + methode.getTypeRetour() + " " + methode.getNom());
                }
            }
        }
    }
}
