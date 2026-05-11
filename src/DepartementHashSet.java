import java.util.*;

public class DepartementHashSet implements IDepartement<Departement> {
    private HashSet<Departement> departements;

    public DepartementHashSet() {
        this.departements = new HashSet<>();
    }

    @Override
    public void ajouterDepartement(Departement d) {
        if (!departements.add(d)) {
            System.out.println("Département déjà existant : " + d.getNomDepartement());
        } else {
            System.out.println("Département ajouté : " + d.getNomDepartement());
        }
    }

    @Override
    public boolean rechercherDepartement(String nomDepartement) {
        for (Departement d : departements) {
            if (d.getNomDepartement().equalsIgnoreCase(nomDepartement)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public boolean rechercherDepartement(Departement dep) {
        return departements.contains(dep);
    }

    @Override
    public void supprimerDepartement(Departement dep) {
        if (departements.remove(dep)) {
            System.out.println("Département supprimé : " + dep.getNomDepartement());
        } else {
            System.out.println("Département introuvable : " + dep.getNomDepartement());
        }
    }

    @Override
    public void afficherDepartements() {
        System.out.println("=== Liste des Départements ===");
        if (departements.isEmpty()) {
            System.out.println("Aucun département.");
        } else {
            for (Departement d : departements) {
                System.out.println(d);
            }
        }
    }

    @Override
    public void trierDepartementsParId() {
        List<Departement> liste = new ArrayList<>(departements);
        liste.sort(Comparator.comparingInt(Departement::getId));
        System.out.println("=== Départements triés par ID ===");
        for (Departement d : liste) {
            System.out.println(d);
        }
    }

    @Override
    public void trierDepartementsParNomEtNombreEmployes() {
        List<Departement> liste = new ArrayList<>(departements);
        liste.sort(Comparator.comparing(Departement::getNomDepartement)
                .thenComparingInt(Departement::getNombreEmployes));
        System.out.println("=== Départements triés par Nom puis Nombre d'Employés ===");
        for (Departement d : liste) {
            System.out.println(d);
        }
    }
}