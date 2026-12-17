package org.example.projet_sae301;

import java.util.ArrayList;

public class ClasseUML {
    
    private String nom;
    private String nompackage;
    private String type;
    private ArrayList<MembreUML> membres = new ArrayList<>();
    private double positionX;
    private double positionY;

    public ClasseUML(String nom, String nompackage, String type, ArrayList<MembreUML> membres){
        this.nom = nom;
        this.nompackage = nompackage;
        this.type = type;
        this.membres = membres;
    }
    
    public void ajouterMembre(MembreUML membre) {
        membres.add(membre);
    }

    public String getNom() {
        return nom;
    }

    public String getNompackage() {
        return nompackage;
    }

    public String getType() {
        return type;
    }

    public ArrayList<MembreUML> getMembres() {
        return membres;
    }

    public double getPositionX() {
        return positionX;
    }

    public double getPositionY() {
        return positionY;
    }

    public void setPosition(double x, double y) {
        this.positionX = x;
        this.positionY = y;
    }
}
