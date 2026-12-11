package org.example.projet_sae301;

public abstract class MembreUML {
    
    protected String nom;
    protected String visibilite;
    
    public MembreUML(String nom, String visibilite) {
        this.nom = nom;
        this.visibilite = visibilite;
    }

    public String getNom() {
        return nom;
    }

    public String getVisibilite() {
        return visibilite;
    }
}
