package org.example.projet_sae301;

import org.junit.jupiter.api.Test;
import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

public class ModeleDiagrammeTest {

    @Test
    public void testerAjoutClasse() {
        ModeleDiagramme modele = new ModeleDiagramme();

        ClasseUML classe = new ClasseUML(
                "TestClasse",
                "",
                "classe",
                new ArrayList<MembreUML>()
        );

        modele.ajouterClasse(classe);

        assertEquals(1, modele.getClasses().size());
        assertTrue(modele.getClasses().contains(classe));
    }
}
