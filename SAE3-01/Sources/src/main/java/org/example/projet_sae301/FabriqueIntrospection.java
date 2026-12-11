package org.example.projet_sae301;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class FabriqueIntrospection {
    public ClasseUML creerClasse(Class<?> c) {
        String nom = c.getName();
        String packageName = "";
        if (c.getPackage() != null) {
            packageName = c.getPackage().getName();
        }
        String type = getTypeClasse(c);
        ClasseUML classeUML = new ClasseUML(nom, packageName, type, new ArrayList<MembreUML>());

        Field[] attributs = c.getDeclaredFields();
        for (Field f : attributs) {
            classeUML.ajouterMembre(creerAttribut(f));
        }

        Constructor<?>[] constructeurs = c.getDeclaredConstructors();
        for (Constructor<?> cons : constructeurs) {
            classeUML.ajouterMembre(creerConstructeur(cons));
        }

        Method[] methodes = c.getDeclaredMethods();
        for (Method m : methodes) {
            classeUML.ajouterMembre(creerMethode(m));
        }
        return classeUML;
    }

    public AttributUML creerAttribut(Field f) {
        String nom = f.getName();
        String visibilite = getVisibilite(f.getModifiers());
        String type = f.getType().getName();
        return new AttributUML(nom, visibilite, type);
    }

    public MethodeUML creerMethode(Method m) {
        String nom = m.getName();
        String visibilite = getVisibilite(m.getModifiers());
        String typeRetour = m.getReturnType().getName();
        ArrayList<String> parametres = getParametres(m.getParameterTypes());
        return new MethodeUML(nom, visibilite, typeRetour, parametres);
    }

    public ConstructeurUML creerConstructeur(Constructor<?> cons) {
        String nom = cons.getName();
        String visibilite = getVisibilite(cons.getModifiers());
        ArrayList<String> parametres = getParametres(cons.getParameterTypes());
        return new ConstructeurUML(nom, visibilite, parametres);
    }

    public List<RelationUML> creerRelations(Class<?> c, Map<String, ClasseUML> classesChargees) {
        List<RelationUML> relations = new ArrayList<RelationUML>();
        ClasseUML source = classesChargees.get(c.getName());
        if (source == null) {
            return relations;
        }

        Class<?> superClasse = c.getSuperclass();
        if (superClasse != null && classesChargees.containsKey(superClasse.getName())) {
            ClasseUML cible = classesChargees.get(superClasse.getName());
            relations.add(new RelationUML("heritage", "1", source, cible));
        }

        Class<?>[] interfaces = c.getInterfaces();
        for (Class<?> iface : interfaces) {
            if (classesChargees.containsKey(iface.getName())) {
                ClasseUML cible = classesChargees.get(iface.getName());
                relations.add(new RelationUML("implementation", "1", source, cible));

            }
        }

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

    private ArrayList<String> getParametres(Class<?>[] typeParametres) {
        ArrayList<String> liste = new ArrayList<String>();
        for (Class<?> param : typeParametres) {
            liste.add(param.getName());
        }
        return liste;
    }
}
