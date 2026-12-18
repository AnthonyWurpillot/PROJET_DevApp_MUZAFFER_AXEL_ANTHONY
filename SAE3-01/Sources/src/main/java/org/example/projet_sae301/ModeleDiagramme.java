package org.example.projet_sae301;

import java.util.ArrayList;

public class ModeleDiagramme implements Sujet {

    private ArrayList<ClasseUML> classes = new ArrayList<>();
    private ArrayList<RelationUML> relations = new ArrayList<>();
    private ArrayList<Observateur> observateurs = new ArrayList<>();
    private ClasseUML classeSelectionnee;
    private ArrayList<PositionClasse> classesAffichees = new ArrayList<>();

    public ModeleDiagramme() {}

    public void ajouterClasse(ClasseUML c) {
        classes.add(c);
        notifierObservateurs();
    }

    public void ajouterRelation(RelationUML r) {
        relations.add(r);
        notifierObservateurs();
    }

    public void ajouterNouvelleClasse(String nom) {
        ajouterClasse(new ClasseUML(nom, "", "classe", new ArrayList<>()));
    }

    public boolean importerPackage(String chemin) {
        classes.clear();
        relations.clear();
        classesAffichees.clear();
        notifierObservateurs();
        AnalyseurPackage analyseur = new AnalyseurPackage(this);
        return analyseur.analyserPackage(chemin);
    }

    public void ajouterObservateur(Observateur o) {
        observateurs.add(o);
    }

    public void supprimerObservateur(Observateur o) {
        observateurs.remove(o);
    }

    public void notifierObservateurs() {
        for (Observateur o : observateurs) {
            o.actualiser(this);
        }
    }

    public ArrayList<ClasseUML> getClasses() {
        return classes;
    }

    public ArrayList<RelationUML> getRelations() {
        return relations;
    }

    public void setClasseSelectionnee(ClasseUML classe) {
        this.classeSelectionnee = classe;
    }

    public ClasseUML getClasseSelectionnee() {
        return classeSelectionnee;
    }

    public void placerClasseDiagramme(ClasseUML c, double x, double y) {
        if (!classesAfficheesContient(c)) {
            classesAffichees.add(new PositionClasse(c, x, y));
            notifierObservateurs();
        }
    }

    private boolean classesAfficheesContient(ClasseUML classe) {
        for (PositionClasse position : classesAffichees) {
            if (position.getClasse() == classe) {
                return true;
            }
        }
        return false;
    }

    public void modifierAffichageMethodes(ClasseUML classe, boolean afficher) {
        for (PositionClasse position : classesAffichees) {
            if (position.getClasse() == classe) {
                position.getGestionnaireAffichage().isAfficherMethode(afficher);
                notifierObservateurs();
                return;
            }
        }
    }

    public void modifierAffichageAttribut(ClasseUML classe, boolean afficher) {
        for (PositionClasse position : classesAffichees) {
            if (position.getClasse() == classe) {
                position.getGestionnaireAffichage().isAfficherMethode(afficher);
                notifierObservateurs();
                return;
            }
        }
    }

    public void modifierAffichageClasse(ClasseUML classe, boolean afficher) {
        for (PositionClasse position : classesAffichees) {
            if (position.getClasse() == classe) {
                position.getGestionnaireAffichage().isAfficherMethode(afficher);
                notifierObservateurs();
                return;
            }
        }
    }

    public ArrayList<PositionClasse> getClassesAffichees() {
        return classesAffichees;
    }
}
