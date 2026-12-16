package org.example.projet_sae301;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class ControleurDiagrammeTest {

    @Test
    public void testerNouvelleClasse() {
        ModeleDiagramme modele = new ModeleDiagramme();

        ControleurDiagramme controleur =
                new ControleurDiagramme(modele);

        controleur.CreerNouvelleClasse();

        assertEquals(1, modele.getClasses().size());
    }
}

