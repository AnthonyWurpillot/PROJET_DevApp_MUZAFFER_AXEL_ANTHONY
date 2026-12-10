package org.example.projet_sae301;

import java.util.ArrayList;

public class MethodeUML extends MembreUML {
    
    private String typeRetour;
    private ArrayList<String> parametres = new ArrayList<>();
    
    public MethodeUML(String nom, String visibilite, String typeRetour, ArrayList<String> parametres){
        super(nom, visibilite);
        this.typeRetour = typeRetour;
        this.parametres = parametres;
    }

    public String getTypeRetour() {
        return typeRetour;
    }

    public ArrayList<String> getParametres() {
        return parametres;
    }
}
