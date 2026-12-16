package org.example.projet_sae301;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class FabriqueIntrospection {
    // Analyse une classe Java complète et construit l'objet ClasseUML correspondant
    public ClasseUML creerClasse(Class<?> c) {
        String nom = c.getName();
        String packageName = "";
        if (c.getPackage() != null) {
            packageName = c.getPackage().getName();
        }
        String type = getTypeClasse(c);
        ClasseUML classeUML = new ClasseUML(nom, packageName, type, new ArrayList<MembreUML>());
        // Récupère uniquement les attributs déclarés dans cette classe (pas ceux hérités)
        Field[] attributs = c.getDeclaredFields();
        for (Field f : attributs) {
            classeUML.ajouterMembre(creerAttribut(f));
        }
        // Récupère tous les constructeurs de la classe
        Constructor<?>[] constructeurs = c.getDeclaredConstructors();
        for (Constructor<?> cons : constructeurs) {
            classeUML.ajouterMembre(creerConstructeur(cons));
        }
        // Récupère uniquement les méthodes déclarées dans cette classe
        Method[] methodes = c.getDeclaredMethods();
        for (Method m : methodes) {
            classeUML.ajouterMembre(creerMethode(m));
        }
        return classeUML;
    }
    // Transforme un attribut Java (Field) en AttributUML
    public AttributUML creerAttribut(Field f) {
        String nom = f.getName();
        String visibilite = getVisibilite(f.getModifiers());
        String type = f.getType().getName();
        return new AttributUML(nom, visibilite, type);
    }
    // Transforme une méthode Java (Method) en MethodeUML
    public MethodeUML creerMethode(Method m) {
        String nom = m.getName();
        String visibilite = getVisibilite(m.getModifiers());
        String typeRetour = m.getReturnType().getName();
        ArrayList<String> parametres = getParametres(m.getParameterTypes());
        return new MethodeUML(nom, visibilite, typeRetour, parametres);
    }
    // Transforme un constructeur Java en ConstructeurUML
    public ConstructeurUML creerConstructeur(Constructor<?> cons) {
        String nom = cons.getName();
        String visibilite = getVisibilite(cons.getModifiers());
        ArrayList<String> parametres = getParametres(cons.getParameterTypes());
        return new ConstructeurUML(nom, visibilite, parametres);
    }
    // Détecte les liens (héritage, implémentation, association) uniquement vers les classes du package chargé
    public List<RelationUML> creerRelations(Class<?> c, Map<String, ClasseUML> classesChargees) {
        List<RelationUML> relations = new ArrayList<RelationUML>();
        ClasseUML source = classesChargees.get(c.getName());
        if (source == null) {
            return relations;
        }
        // 1. Détection de l'héritage (extends)
        Class<?> superClasse = c.getSuperclass();
        if (superClasse != null && classesChargees.containsKey(superClasse.getName())) {
            ClasseUML cible = classesChargees.get(superClasse.getName());
            relations.add(new RelationUML("heritage", "1", source, cible));
        }
        // 2. Détection des interfaces implémentées (implements)
        Class<?>[] interfaces = c.getInterfaces();
        for (Class<?> iface : interfaces) {
            if (classesChargees.containsKey(iface.getName())) {
                ClasseUML cible = classesChargees.get(iface.getName());
                relations.add(new RelationUML("implementation", "1", source, cible));

            }
        }
        // 3. Détection des associations (un attribut dont le type est une autre classe du package)
        Field[] attributs = c.getDeclaredFields();
        for (Field f : attributs) {
            Class<?> typeAttribut = f.getType();
            if (classesChargees.containsKey(typeAttribut.getName())) {
                ClasseUML cible = classesChargees.get(typeAttribut.getName());
                relations.add(new RelationUML("association", "0..1", source, cible));

            }
        }

        return relations;
    }
    // Détermine si c'est une interface, une classe abstraite ou une classe normale
    private String getTypeClasse(Class<?> c) {
        if (c.isInterface()) {
            return "interface";
        }
        int mod = c.getModifiers();
        if (Modifier.isAbstract(mod)) {
            return "abstraite";
        }
        return "classe";
    }
    // Convertit les modificateurs Java en symboles UML (+, -, #, ~)
    private String getVisibilite(int acces) {
        if (Modifier.isPublic(acces)) {
            return "+";
        }
        if (Modifier.isPrivate(acces)) {
            return "-";
        }
        if (Modifier.isProtected(acces)) {
            return "#";
        }
        return "~";
    }
    // Récupère la liste des noms de types des paramètres d'une méthode ou d'un constructeur
    private ArrayList<String> getParametres(Class<?>[] typeParametres) {
        ArrayList<String> liste = new ArrayList<String>();
        for (Class<?> param : typeParametres) {
            liste.add(param.getName());
        }
        return liste;
    }
}
