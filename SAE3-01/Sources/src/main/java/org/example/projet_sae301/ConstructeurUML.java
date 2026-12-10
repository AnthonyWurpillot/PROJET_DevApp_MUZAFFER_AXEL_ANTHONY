package org.example.projet_sae301;

import java.util.ArrayList;

public class ConstructeurUML extends MembreUML{
    
    private ArrayList<String> parametres = new ArrayList<>();

    public ConstructeurUML(String nom, String visibilite, ArrayList<String> param){
        super(nom, visibilite);
        this.parametres = param;
    }

    public ArrayList<String> getParametres() {
        return parametres;
    }
}

