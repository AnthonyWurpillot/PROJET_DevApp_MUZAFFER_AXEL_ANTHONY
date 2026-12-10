package org.example.projet_sae301;

public class RelationUML {

    private String type;
    private String cardinalite;
    private ClasseUML source;
    private ClasseUML cible;
    
    public RelationUML(String type, String cardinalite, ClasseUML source, ClasseUML cible) {
        this.type = type;
        this.cardinalite = cardinalite;
        this.source = source;
        this.cible = cible;
    }

    public String getType() {
        return type;
    }

    public String getCardinalite() {
        return cardinalite;
    }

    public ClasseUML getSource() {
        return source;
    }

    public ClasseUML getCible() {
        return cible;
    }
}
