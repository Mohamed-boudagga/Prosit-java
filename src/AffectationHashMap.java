import java.util.*;

public class AffectationHashMap {
    private HashMap<Employe, Departement> affectations;

    public AffectationHashMap() {
        this.affectations = new HashMap<>();
    }

    // 2. Affectation d'un employé à un département
    public void ajouterEmployeDepartement(Employe e, Departement d) {
        if (affectations.containsKey(e)) {
            System.out.println("L'employé " + e.getNom() + " est déjà affecté au département : "
                    + affectations.get(e).getNomDepartement() + ". Affectation ignorée.");
        } else {
            affectations.put(e, d);
            System.out.println("Employé " + e.getNom() + " affecté au département " + d.getNomDepartement());
        }
    }

    // 3a. Affichage des affectations
    public void afficherEmployesEtDepartements() {
        System.out.println("=== Affectations Employés–Départements ===");
        if (affectations.isEmpty()) {
            System.out.println("Aucune affectation.");
            return;
        }
        for (Map.Entry<Employe, Departement> entry : affectations.entrySet()) {
            System.out.println(entry.getKey() + " --> " + entry.getValue());
        }
    }

    // 4. Suppression d'un employé
    public void supprimerEmploye(Employe e) {
        if (affectations.remove(e) != null) {
            System.out.println("Employé supprimé : " + e.getNom());
        } else {
            System.out.println("Employé introuvable : " + e.getNom());
        }
    }

    // 5. Suppression d'une affectation précise
    public void supprimerEmployeEtDepartement(Employe e, Departement d) {
        Departement dept = affectations.get(e);
        if (dept != null && dept.equals(d)) {
            affectations.remove(e);
            System.out.println("Affectation supprimée : " + e.getNom() + " -> " + d.getNomDepartement());
        } else {
            System.out.println("Affectation introuvable pour : " + e.getNom() + " -> " + d.getNomDepartement());
        }
    }

    // 6. Affichage de la liste des employés
    public void afficherEmployes() {
        System.out.println("=== Liste des Employés ===");
        if (affectations.isEmpty()) {
            System.out.println("Aucun employé.");
            return;
        }
        for (Employe e : affectations.keySet()) {
            System.out.println(e);
        }
    }

    // 7. Affichage de la liste des départements
    public void afficherDepartements() {
        System.out.println("=== Liste des Départements (associés) ===");
        if (affectations.isEmpty()) {
            System.out.println("Aucun département.");
            return;
        }
        // Use a Set to avoid duplicates
        Set<Departement> depts = new HashSet<>(affectations.values());
        for (Departement d : depts) {
            System.out.println(d);
        }
    }

    // 8. Recherche d'un employé
    public boolean rechercherEmploye(Employe e) {
        return affectations.containsKey(e);
    }

    // 9. Recherche d'un département
    public boolean rechercherDepartement(Departement d) {
        return affectations.containsValue(d);
    }

    // 10. Tri des employés selon leur identifiant
    public TreeMap<Employe, Departement> trierMap() {
        return new TreeMap<>(affectations);
    }
}