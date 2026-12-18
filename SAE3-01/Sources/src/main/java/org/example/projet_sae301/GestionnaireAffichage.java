package org.example.projet_sae301;

public class GestionnaireAffichage {

    private boolean AfficherClasse = true;
    private boolean AfficherAttribut = true;
    private boolean AfficherMethode = true;

    public boolean isAfficherAttribut() {
            return  AfficherAttribut;
    }

    public void setAfficherAttribut(boolean afficherAttribut) {
        this.AfficherAttribut = afficherAttribut;
    }

    public boolean isAfficherClasse() {
        return AfficherClasse;
    }

    public void setAfficherClasse(boolean afficherClasse) {
        this.AfficherClasse = afficherClasse;
    }

    public boolean isAfficherMethode(boolean afficher) {
        return AfficherMethode;
    }

    public void setAfficherMethode(boolean afficherMethode) {
        this.AfficherMethode = afficherMethode;
    }
}
