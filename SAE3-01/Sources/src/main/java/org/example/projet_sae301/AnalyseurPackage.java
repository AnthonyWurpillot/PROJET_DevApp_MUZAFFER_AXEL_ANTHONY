
package org.example.projet_sae301;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class AnalyseurPackage {

    // Attribut permettant de créer les objets UML
    private FabriqueIntrospection fabrique;
    private ModeleDiagramme modele;

    public AnalyseurPackage(ModeleDiagramme modele) {
        this.fabrique = new FabriqueIntrospection();
        this.modele = modele;
    }

    //  Récupérer la liste des classes du package

    private List<File> recupererFichiersClass(File dossier) {
        List<File> fichiers = new ArrayList<>();
        File[] contenu = dossier.listFiles();

        if (contenu != null) {
            for (File fichier : contenu) {

                // Si dossier, on explore son contenu
                if (fichier.isDirectory()) {
                    fichiers.addAll(recupererFichiersClass(fichier));

                    // On récupère les fichiers .class SAUF LES INUTILES
                } else if (fichier.getName().endsWith(".class")
                        && !fichier.getName().equals("module-info.class")
                        && !fichier.getName().equals("package-info.class")) {

                    fichiers.add(fichier);
                }
            }
        }
        return fichiers;
    }

    public ModeleDiagramme analyserPackage(String chemin) {

        try {
            // 1. Créer un nouveau ModeleDiagramme
            //ModeleDiagramme modele = new ModeleDiagramme();

            // 2. Recuperer le dossier à analyser
            File dossier = new File(chemin);

            // 3. Recuperer les .class
            List<File> fichiers = recupererFichiersClass(dossier);

            // 4. Liste des classes Java récupérées
            List<Class<?>> classes = new ArrayList<>();

            // 5. Charger les classes java
            for (File fichier : fichiers) {
                // Recuperer le nom de la classe
                String cheminComplet = fichier.getAbsolutePath();
                String cheminDossier = dossier.getAbsolutePath();

                String nomClasse = cheminComplet.substring(cheminDossier.length() + 1);

                // Transformer le chemin en nom de package java
                nomClasse = nomClasse.replace(File.separatorChar, '.');

                // Retirer l'extension .class
                nomClasse = nomClasse.substring(0, nomClasse.length() - 6);

                // Charger la classe
                Class<?> classe = Class.forName(nomClasse);
                classes.add(classe);
            }

            // 6. Transformer les classes Java en objets UML
            for (Class<?> classe : classes) {

                ClasseUML classeUML = fabrique.creerClasse(classe);

                modele.ajouterClasse(classeUML);
            }

            // 7. Créer les relations entre les classes
            Map<String, ClasseUML> classesChargees = new HashMap<>();

            for (ClasseUML classe : modele.getClasses()) {
                classesChargees.put(classe.getNom(), classe);
            }

            // 8. Ajouter les relations au modèle
            for (Class<?> classe : classes) {
                List<RelationUML> relations =
                        fabrique.creerRelations(classe, classesChargees);

                for (RelationUML relation : relations) {
                    modele.ajouterRelation(relation);
                }
            }

            return modele;

        } catch (Exception e) {
            System.err.println("Erreur lors de l'analyse du package !!! " + e.getMessage());
            return null;
        }
    }

}
