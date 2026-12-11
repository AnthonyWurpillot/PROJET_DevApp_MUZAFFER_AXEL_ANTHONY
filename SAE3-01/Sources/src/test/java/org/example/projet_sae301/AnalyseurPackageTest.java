package org.example.projet_sae301;

import org.junit.jupiter.api.Test;
import java.io.File;

import static org.junit.jupiter.api.Assertions.*;

public class AnalyseurPackageTest {

    @Test
    public void testerAnalyserPackage() throws Exception {

        File dossier = new File("target/classes");

        ModeleDiagramme modele = new ModeleDiagramme();
        AnalyseurPackage analyseur = new AnalyseurPackage(modele);

        analyseur.analyserPackage(dossier.getAbsolutePath());

        assertNotNull(modele);

        boolean classeUMLTrouvee = false;
        boolean membreUMLTrouve = false;
        boolean fabriqueTrouvee = false;
        boolean modeleTrouve = false;

        for (ClasseUML classe : modele.getClasses()) {

            if (classe.getNom().endsWith("ClasseUML")) {
                classeUMLTrouvee = true;
            }

            if (classe.getNom().endsWith("MembreUML")) {
                membreUMLTrouve = true;
            }

            if (classe.getNom().endsWith("FabriqueIntrospection")) {
                fabriqueTrouvee = true;
            }

            if (classe.getNom().endsWith("ModeleDiagramme")) {
                modeleTrouve = true;
            }
        }

        assertTrue(classeUMLTrouvee);
        assertTrue(membreUMLTrouve);
        assertTrue(fabriqueTrouvee);
        assertTrue(modeleTrouve);

        boolean membresTrouves = false;

        for (ClasseUML classe : modele.getClasses()) {
            if (!classe.getMembres().isEmpty()) {
                membresTrouves = true;
            }
        }

        assertTrue(membresTrouves);
        assertFalse(modele.getRelations().isEmpty());
    }
}
