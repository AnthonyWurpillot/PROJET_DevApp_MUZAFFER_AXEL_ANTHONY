package org.example.projet_sae301;

public class PositionClasse {

    private ClasseUML classe;
    private double x;
    private double y;

    private GestionnaireAffichage gestaffichage = new GestionnaireAffichage();

    public PositionClasse(ClasseUML classe, double x, double y) {
        this.classe = classe;
        this.x = x;
        this.y = y;
    }

    public GestionnaireAffichage getGestionnaireAffichage() {
        return  gestaffichage;
    }

    public ClasseUML getClasse() {
        return classe;
    }

    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }
}
