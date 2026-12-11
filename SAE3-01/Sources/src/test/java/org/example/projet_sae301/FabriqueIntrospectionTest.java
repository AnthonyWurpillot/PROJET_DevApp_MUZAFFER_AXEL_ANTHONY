package org.example.projet_sae301;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class FabriqueIntrospectionTest {
    private  FabriqueIntrospection fabrique;

    @BeforeEach
    public void setUp() {
        fabrique = new FabriqueIntrospection();
    }

    @Test
    public void testCreerClasseNormale() {
        ClasseUML classe= fabrique.creerClasse(RelationUML.class);

        assertNotNull(classe);
        assertEquals("org.example.projet_sae301.RelationUML", classe.getNom());
        assertEquals("org.example.projet_sae301", classe.getNompackage());
        assertEquals("classe", classe.getType());
        assertTrue(classe.getMembres().size() > 0);
    }

    @Test
    public void TestCreerClasseAbstraite() {
        ClasseUML classe = fabrique.creerClasse(MembreUML.class);
        assertEquals("abstraite", classe.getType());
    }

    @Test
    public void TestCreerInterface() {
        ClasseUML classe = fabrique.creerClasse(List.class);
        assertEquals("interface", classe.getType());
    }

    @Test
    public void TestCreerAttribut() throws NoSuchFieldException {
        Field champ = RelationUML.class.getDeclaredField("type");
        AttributUML attribut = fabrique.creerAttribut(champ);
        assertEquals("type", attribut.nom);
        assertEquals("-", attribut.visibilite);
        assertEquals("java.lang.String", attribut.getType());
    }

    @Test
    public void testCreerMethode() throws NoSuchMethodException {
        Method methode = RelationUML.class.getDeclaredMethod("getType");
        MethodeUML methodeUML = fabrique.creerMethode(methode);
        assertEquals("getType", methodeUML.nom);
        assertEquals("+", methodeUML.visibilite);
        assertEquals(0, methodeUML.getParametres().size());
    }

    @Test
    public void TestCreerConstructeur() throws NoSuchMethodException {
        Constructor<?> cons = RelationUML.class.getDeclaredConstructor(
                String.class, String.class, ClasseUML.class, ClasseUML.class);
        ConstructeurUML consUML = fabrique.creerConstructeur(cons);
        assertEquals("org.example.projet_sae301.RelationUML", consUML.nom);
        assertEquals("+", consUML.visibilite);
        assertEquals(4, consUML.getParametres().size());
    }

    @Test
    public void testCreerRelationHeritageEtAssociation() {
        Map<String, ClasseUML> classesChargees = new HashMap<String, ClasseUML>();

        ClasseUML membre = fabrique.creerClasse(MembreUML.class);
        ClasseUML methode = fabrique.creerClasse(MethodeUML.class);
        ClasseUML relation = fabrique.creerClasse(RelationUML.class);
        ClasseUML classeUML = fabrique.creerClasse(ClasseUML.class);

        classesChargees.put(membre.getNom(), membre);
        classesChargees.put(methode.getNom(), methode);
        classesChargees.put(relation.getNom(), relation);
        classesChargees.put(classeUML.getNom(), classeUML);

        //Test heritage : MethodeUML extend MembreUML
        List<RelationUML> relMethode = fabrique.creerRelations(MethodeUML.class, classesChargees);
        assertEquals(1, relMethode.size());
        assertEquals("heritage", relMethode.get(0).getType());
        assertEquals("1", relMethode.get(0).getCardinalite());
        assertEquals(methode, relMethode.get(0).getSource());
        assertEquals(membre, relMethode.get(0).getCible());

        //Test association 2 attribut (source, cible) de type classUML
        List<RelationUML> relRelation = fabrique.creerRelations(RelationUML.class, classesChargees);
        assertEquals(2, relRelation.size());
        assertEquals("association", relRelation.get(0).getType());
        assertEquals("0..1", relRelation.get(0).getCardinalite());
        assertEquals(relation, relRelation.get(0).getSource());
        assertEquals(classeUML, relRelation.get(0).getCible());
    }
}