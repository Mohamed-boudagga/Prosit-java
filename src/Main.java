import java.util.*;

public class Main {
    public static void main(String[] args) {


        System.out.println("========== PROSIT 9 : Gestion des Départements ==========\n");

        DepartementHashSet gestionDepts = new DepartementHashSet();

        Departement d1 = new Departement(1, "Informatique", 10);
        Departement d2 = new Departement(2, "RH", 5);
        Departement d3 = new Departement(3, "Finance", 8);
        Departement d4 = new Departement(1, "Informatique", 10); // duplicate of d1

        // Ajout
        gestionDepts.ajouterDepartement(d1);
        gestionDepts.ajouterDepartement(d2);
        gestionDepts.ajouterDepartement(d3);
        gestionDepts.ajouterDepartement(d4); // should notify duplicate

        System.out.println();
        gestionDepts.afficherDepartements();

        // Recherche par nom
        System.out.println("\nRecherche 'RH': " + gestionDepts.rechercherDepartement("RH"));
        System.out.println("Recherche 'Marketing': " + gestionDepts.rechercherDepartement("Marketing"));

        // Recherche par objet
        System.out.println("Recherche objet d2: " + gestionDepts.rechercherDepartement(d2));

        // Tri par ID
        System.out.println();
        gestionDepts.trierDepartementsParId();

        // Tri par Nom et NombreEmployés
        System.out.println();
        gestionDepts.trierDepartementsParNomEtNombreEmployes();

        // Suppression
        System.out.println();
        gestionDepts.supprimerDepartement(d2);
        gestionDepts.afficherDepartements();


        System.out.println("\n========== PROSIT 10 : Gestion des Affectations ==========\n");

        AffectationHashMap affectation = new AffectationHashMap();

        Employe e1 = new Employe(1, "Ben Ali", "Ahmed", 3000);
        Employe e2 = new Employe(2, "Trabelsi", "Sara", 2500);
        Employe e3 = new Employe(3, "Mansour", "Karim", 4000);
        Employe e4 = new Employe(4, "Jrad", "Ines", 3500);

        Departement dept1 = new Departement(1, "Informatique", 10);
        Departement dept2 = new Departement(2, "RH", 5);
        Departement dept3 = new Departement(3, "Finance", 8);

        // 3b. Ajout de plusieurs couples
        affectation.ajouterEmployeDepartement(e1, dept1);
        affectation.ajouterEmployeDepartement(e2, dept2);
        affectation.ajouterEmployeDepartement(e3, dept1);
        affectation.ajouterEmployeDepartement(e4, dept3);

        System.out.println();
        affectation.afficherEmployesEtDepartements();

        // 3c. Tentative d'affecter un même employé à deux départements
        System.out.println("\n-- Tentative d'affecter e1 à dept2 (déjà dans dept1) --");
        affectation.ajouterEmployeDepartement(e1, dept2);
        // Observation : la structure HashMap ne permet pas d'avoir deux valeurs pour la même clé.
        // L'employé e1 reste affecté à dept1 grâce à notre vérification containsKey().

        // 6. Afficher les employés
        System.out.println();
        affectation.afficherEmployes();

        // 7. Afficher les départements
        System.out.println();
        affectation.afficherDepartements();

        // 8. Recherche d'un employé
        System.out.println("\nRecherche e2: " + affectation.rechercherEmploye(e2));
        System.out.println("Recherche new Employe(99,...): " + affectation.rechercherEmploye(new Employe(99, "X", "Y", 0)));

        // 9. Recherche d'un département
        System.out.println("Recherche dept3: " + affectation.rechercherDepartement(dept3));
        System.out.println("Recherche new Departement(99,...): " + affectation.rechercherDepartement(new Departement(99, "Inconnu", 0)));

        // 4. Suppression d'un employé
        System.out.println();
        affectation.supprimerEmploye(e3);
        affectation.afficherEmployesEtDepartements();

        // 5. Suppression d'une affectation précise
        System.out.println();
        affectation.supprimerEmployeEtDepartement(e4, dept3); // exists
        affectation.supprimerEmployeEtDepartement(e1, dept3); // wrong dept
        affectation.afficherEmployesEtDepartements();

        // 10. Tri par ID (TreeMap)
        System.out.println("\n-- Affectations triées par ID employé --");
        // Re-add for demo
        affectation.ajouterEmployeDepartement(e3, dept2);
        affectation.ajouterEmployeDepartement(e4, dept1);
        TreeMap<Employe, Departement> triee = affectation.trierMap();
        for (Map.Entry<Employe, Departement> entry : triee.entrySet()) {
            System.out.println(entry.getKey() + " --> " + entry.getValue());
        }
    }
}
