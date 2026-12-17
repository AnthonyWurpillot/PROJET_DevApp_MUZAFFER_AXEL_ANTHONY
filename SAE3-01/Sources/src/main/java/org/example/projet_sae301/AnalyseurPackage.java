
package org.example.projet_sae301;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.net.URL;
import java.net.URLClassLoader;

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

    public boolean analyserPackage(String chemin) {

        try {

            // 1. Recuperer le dossier à analyser
            File dossier = new File(chemin);

            // 2. Recuperer les .class
            List<File> fichiers = recupererFichiersClass(dossier);

            // 3. Liste des classes Java récupérées
            List<Class<?>> classes = new ArrayList<>();

            // -- ClassLoader (pour analyser un package hors du PATH) --
            URL dossierUrl = dossier.toURI().toURL();
            URLClassLoader loader = new URLClassLoader(
                new URL[]{dossierUrl}, getClass().getClassLoader());

            // 4. Charger les classes java
            for (File fichier : fichiers) {
                // Recuperer le nom de la classe
                String cheminComplet = fichier.getAbsolutePath();
                String cheminDossier = dossier.getAbsolutePath();

                String nomClasse = cheminComplet.substring(cheminDossier.length() + 1);

                // Transformer le chemin en nom de package java
                nomClasse = nomClasse.replace(File.separatorChar, '.');

                // Retirer l'extension .class
                nomClasse = nomClasse.substring(0, nomClasse.length() - 6);

                // Charger la classe | attributs
                Class<?> classe = Class.forName(nomClasse, true, loader);
                classes.add(classe);
            }

            // 5. Transformer les classes Java en objets UML
            for (Class<?> classe : classes) {

                ClasseUML classeUML = fabrique.creerClasse(classe);

                modele.ajouterClasse(classeUML);
            }

            // 6. Créer les relations entre les classes
            Map<String, ClasseUML> classesChargees = new HashMap<>();

            for (ClasseUML classe : modele.getClasses()) {
                classesChargees.put(classe.getNom(), classe);
            }

            // 7. Ajouter les relations au modèle
            for (Class<?> classe : classes) {
                List<RelationUML> relations =
                        fabrique.creerRelations(classe, classesChargees);

                for (RelationUML relation : relations) {
                    modele.ajouterRelation(relation);
                }
            }
            
            return true;

        } catch (Exception | LinkageError e) {
            System.err.println("Erreur lors de l'analyse du package !!! " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

}
