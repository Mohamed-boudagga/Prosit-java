import model.*;
import enums.Food;
import exceptions.InvalidAgeException;
import exceptions.ZooFullException;

import java.util.Scanner;

public class ZooManagement {

    static Scanner scanner = new Scanner(System.in);
    static Zoo     zoo     = null;

    public static void main(String[] args) {
        System.out.println("╔══════════════════════════════╗");
        System.out.println("║     ZOO MANAGEMENT SYSTEM    ║");
        System.out.println("╚══════════════════════════════╝");

        int choix;
        do {
            afficherMenuPrincipal();
            choix = lireEntier("Votre choix : ");
            switch (choix) {
                case 1  -> menuCreerZoo();
                case 2  -> menuAjouterAnimal();
                case 3  -> menuSupprimerAnimal();
                case 4  -> menuAfficherAnimaux();
                case 5  -> menuRechercherAnimal();
                case 6  -> menuAfficherInfoZoo();
                case 7  -> menuComparerZoos();
                case 8  -> menuTesterExceptions();
                case 9  -> menuTesterInterfaces();
                case 0  -> System.out.println("Au revoir !");
                default -> System.out.println("Choix invalide.");
            }
        } while (choix != 0);

        scanner.close();
    }

    // ─────────────────────────────────────────────
    //  MENU PRINCIPAL
    // ─────────────────────────────────────────────
    static void afficherMenuPrincipal() {
        System.out.println("\n==============================");
        System.out.println("        MENU PRINCIPAL        ");
        System.out.println("==============================");
        System.out.println(" 1. Creer un Zoo");
        System.out.println(" 2. Ajouter un Animal");
        System.out.println(" 3. Supprimer un Animal");
        System.out.println(" 4. Afficher tous les Animaux");
        System.out.println(" 5. Rechercher un Animal");
        System.out.println(" 6. Infos du Zoo");
        System.out.println(" 7. Comparer deux Zoos");
        System.out.println(" 8. Tester les Exceptions (Prosit 7)");
        System.out.println(" 9. Tester les Interfaces (Prosit 8)");
        System.out.println(" 0. Quitter");
        System.out.println("==============================");
    }

    // ─────────────────────────────────────────────
    //  1. CREER UN ZOO
    // ─────────────────────────────────────────────
    static void menuCreerZoo() {
        System.out.println("\n--- Creer un Zoo ---");
        System.out.print("Nom du zoo : ");
        String nom = scanner.nextLine().trim();
        System.out.print("Ville      : ");
        String ville = scanner.nextLine().trim();
        try {
            zoo = new Zoo(nom, ville);
            System.out.println("Zoo '" + nom + "' cree avec succes !");
        } catch (IllegalArgumentException e) {
            System.out.println("Erreur : " + e.getMessage());
        }
    }

    // ─────────────────────────────────────────────
    //  2. AJOUTER UN ANIMAL
    // ─────────────────────────────────────────────
    static void menuAjouterAnimal() {
        if (zoo == null) { System.out.println("Creez d'abord un zoo (option 1)."); return; }

        System.out.println("\n--- Type d'animal ---");
        System.out.println(" 1. Animal simple");
        System.out.println(" 2. Animal Aquatique");
        System.out.println(" 3. Animal Terrestre");
        System.out.println(" 4. Dauphin (Dolphin)");
        System.out.println(" 5. Pingouin (Penguin)");
        int type = lireEntier("Type : ");

        System.out.print("Nom     : ");
        String nom = scanner.nextLine().trim();
        int age = lireEntier("Age     : ");
        System.out.print("Famille : ");
        String famille = scanner.nextLine().trim();
        boolean mammifere = lireOuiNon("Mammifere ? (o/n) : ");

        Animal animal = null;
        switch (type) {
            case 1 -> animal = new Animal(famille, nom, age, mammifere);
            case 2 -> {
                System.out.print("Habitat : ");
                String habitat = scanner.nextLine().trim();
                animal = new Aquatic(famille, nom, age, mammifere, habitat);
            }
            case 3 -> {
                int pattes = lireEntier("Nombre de pattes : ");
                animal = new Terrestrial(famille, nom, age, mammifere, pattes);
            }
            case 4 -> {
                System.out.print("Habitat : ");
                String habitat = scanner.nextLine().trim();
                float vitesse = lireFloat("Vitesse de nage (km/h) : ");
                animal = new Dolphin(nom, age, habitat, vitesse);
            }
            case 5 -> {
                System.out.print("Habitat : ");
                String habitat = scanner.nextLine().trim();
                float profondeur = lireFloat("Profondeur max (m) : ");
                animal = new Penguin(nom, age, habitat, profondeur);
            }
            default -> { System.out.println("Type invalide."); return; }
        }

        boolean ok = zoo.addAnimal(animal);
        if (ok) System.out.println("Animal '" + nom + "' ajoute !");
        else    System.out.println("Echec : zoo plein ou animal deja present.");
    }

    // ─────────────────────────────────────────────
    //  3. SUPPRIMER UN ANIMAL
    // ─────────────────────────────────────────────
    static void menuSupprimerAnimal() {
        if (zoo == null) { System.out.println("Creez d'abord un zoo."); return; }
        System.out.println("\n--- Supprimer un Animal ---");
        System.out.print("Nom de l'animal : ");
        String nom = scanner.nextLine().trim();
        boolean ok = zoo.removeAnimal(nom);
        if (ok) System.out.println("Animal '" + nom + "' supprime.");
        else    System.out.println("Animal '" + nom + "' introuvable.");
    }

    // ─────────────────────────────────────────────
    //  4. AFFICHER TOUS LES ANIMAUX
    // ─────────────────────────────────────────────
    static void menuAfficherAnimaux() {
        if (zoo == null) { System.out.println("Creez d'abord un zoo."); return; }
        zoo.displayAnimals();
    }

    // ─────────────────────────────────────────────
    //  5. RECHERCHER UN ANIMAL
    // ─────────────────────────────────────────────
    static void menuRechercherAnimal() {
        if (zoo == null) { System.out.println("Creez d'abord un zoo."); return; }
        System.out.println("\n--- Rechercher un Animal ---");
        System.out.print("Nom de l'animal : ");
        String nom = scanner.nextLine().trim();
        int index = zoo.findAnimal(nom);
        if (index >= 0) System.out.println("Animal '" + nom + "' trouve a l'index : " + index);
        else            System.out.println("Animal '" + nom + "' introuvable.");
    }

    // ─────────────────────────────────────────────
    //  6. INFOS DU ZOO
    // ─────────────────────────────────────────────
    static void menuAfficherInfoZoo() {
        if (zoo == null) { System.out.println("Creez d'abord un zoo."); return; }
        System.out.println("\n--- Infos du Zoo ---");
        zoo.displayZoo();
        System.out.println("Animaux presents : " + zoo.getAnimalCount() + " / " + zoo.getNbrCages());
        System.out.println("Zoo plein ? " + (zoo.isZooFull() ? "Oui" : "Non"));
    }

    // ─────────────────────────────────────────────
    //  7. COMPARER DEUX ZOOS
    // ─────────────────────────────────────────────
    static void menuComparerZoos() {
        if (zoo == null) { System.out.println("Creez d'abord un zoo (option 1)."); return; }
        System.out.println("\n--- 2eme Zoo pour comparer ---");
        System.out.print("Nom du 2eme zoo : ");
        String nom = scanner.nextLine().trim();
        System.out.print("Ville           : ");
        String ville = scanner.nextLine().trim();
        Zoo zoo2 = new Zoo(nom, ville);
        int nb = lireEntier("Nombre d'animaux a ajouter dans ce zoo : ");
        for (int i = 0; i < nb; i++) {
            System.out.print("  Nom de l'animal " + (i + 1) + " : ");
            String nomA = scanner.nextLine().trim();
            zoo2.addAnimal(new Animal("Unknown", nomA, 1, false));
        }
        Zoo plusGrand = zoo.getBiggerZoo(zoo2);
        System.out.println("\nLe zoo avec le plus d'animaux est : " + plusGrand.getName());
        System.out.println("  " + zoo.getName()  + " : " + zoo.getAnimalCount()  + " animaux");
        System.out.println("  " + zoo2.getName() + " : " + zoo2.getAnimalCount() + " animaux");
    }

    // ─────────────────────────────────────────────
    //  8. TESTER LES EXCEPTIONS (Prosit 7)
    // ─────────────────────────────────────────────
    static void menuTesterExceptions() {
        System.out.println("\n--- Test Exceptions (Prosit 7) ---");
        ZooWithExceptions smallZoo = new ZooWithExceptions("Test Zoo", "Tunis");
        Animal[] animaux = {
                new Animal("Mammal",  "Lion",   4,  true),
                new Animal("Bird",    "Aigle",  2,  false),
                new Animal("Reptile", "Gecko",  1,  false),
                new Animal("Mammal",  "Ours",   -1, true),
                new Animal("Fish",    "Requin", 3,  false)
        };
        for (Animal a : animaux) {
            try {
                smallZoo.addAnimal(a);
                System.out.println("[OK] Ajoute : " + a.getName() +
                        " | Total : " + smallZoo.getAnimalCount());
            } catch (InvalidAgeException e) {
                System.out.println("[InvalidAgeException] " + a.getName() + " -> " + e.getMessage());
            } catch (ZooFullException e) {
                System.out.println("[ZooFullException]    " + a.getName() + " -> " + e.getMessage());
            }
        }
    }

    // ─────────────────────────────────────────────
    //  9. TESTER LES INTERFACES (Prosit 8)
    // ─────────────────────────────────────────────
    static void menuTesterInterfaces() {
        System.out.println("\n--- Test Interfaces (Prosit 8) ---");

        Aquatic     requin  = new Aquatic("Fish",   "Requin",  5, false, "ocean");
        Penguin     pingu   = new Penguin("Pingu",  2, "arctique", 150.0f);
        Terrestrial ours    = new Terrestrial("Mammal", "Ours", 4, true, 4);
        Dolphin     flipper = new Dolphin("Flipper", 6, "mer", 45.5f);

        System.out.println("\n-- Aquatic : Carnivore<Food> --");
        requin.eatMeat(Food.MEAT);
        pingu.eatMeat(Food.MEAT);

        System.out.println("\n-- Dolphin : herite Aquatic --");
        flipper.eatMeat(Food.MEAT);
        flipper.swim();

        System.out.println("\n-- Terrestrial : Omnivore<Food> --");
        ours.eatMeat(Food.MEAT);
        ours.eatPlant(Food.PLANT);
        ours.eatPlantAndMeet(Food.BOTH);
    }

    // ─────────────────────────────────────────────
    //  UTILITAIRES
    // ─────────────────────────────────────────────
    static int lireEntier(String message) {
        while (true) {
            System.out.print(message);
            try { return Integer.parseInt(scanner.nextLine().trim()); }
            catch (NumberFormatException e) { System.out.println("Entier requis."); }
        }
    }

    static float lireFloat(String message) {
        while (true) {
            System.out.print(message);
            try { return Float.parseFloat(scanner.nextLine().trim()); }
            catch (NumberFormatException e) { System.out.println("Nombre decimal requis."); }
        }
    }

    static boolean lireOuiNon(String message) {
        System.out.print(message);
        String rep = scanner.nextLine().trim().toLowerCase();
        return rep.equals("o") || rep.equals("oui");
    }
}