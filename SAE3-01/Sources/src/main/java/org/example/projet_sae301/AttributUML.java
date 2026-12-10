package org.example.projet_sae301;

public class AttributUML extends MembreUML{

    private String type;

    public AttributUML(String nom, String visibilite, String type){
        super(nom, visibilite);
        this.type = type;
    }

    public String getType() {
        return type;
    }
    
}