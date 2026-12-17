package org.example.projet_sae301;

import java.util.ArrayList;

public class ModeleDiagramme implements Sujet{

    private AnalyseurPackage analyseur = new AnalyseurPackage(this);
    private ArrayList<ClasseUML> classes = new ArrayList<>();
    private ArrayList<RelationUML> relations = new ArrayList<>();
    private ArrayList<Observateur> observateurs = new ArrayList<>();

    private ClasseUML classeSelectionnee;
    private ArrayList<ClasseUML> classesAffichees = new ArrayList<>();

    public ModeleDiagramme() {
        
    }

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

    public void importerPackage(String chemin) {
        analyseur.analyserPackage(chemin);
    }

    public void ajouterObservateur(Observateur o) {
        observateurs.add(o);
    }

    public void supprimerObservateur(Observateur o){
        observateurs.remove(o);
    }

    public void notifierObservateurs(){
        for(Observateur o : observateurs){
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
        if (!classesAffichees.contains(c)) {
            c.setPosition(x, y);
            classesAffichees.add(c);
            notifierObservateurs();
        }
    }

    public ArrayList<ClasseUML> getClassesAffichees() {
        return classesAffichees;
    }

}
