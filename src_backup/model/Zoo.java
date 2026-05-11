package model;

// =====================================================
// PROSIT 2 - Instruction 5  : Création de la classe Zoo
// PROSIT 3 - Instructions 10-15 : Gestion des animaux
// PROSIT 4 - Instructions 17-19 : Encapsulation + packages
// =====================================================
public class Zoo {

    // PROSIT 3 - Instruction 14 : constante pour le nombre de cages
    public static final int MAX_CAGES = 25;

    private String   name;
    private String   city;
    private int      nbrCages;
    private Animal[] animals;
    private int      animalCount;

    // Constructeur par défaut
    public Zoo() {
        this.nbrCages    = MAX_CAGES;
        this.animals     = new Animal[MAX_CAGES];
        this.animalCount = 0;
    }

    // Constructeur paramétré
    public Zoo(String name, String city) {
        setName(name);
        this.city        = city;
        this.nbrCages    = MAX_CAGES;
        this.animals     = new Animal[MAX_CAGES];
        this.animalCount = 0;
    }

    // ---------- Getters & Setters ----------

    public String getName() { return name; }

    // PROSIT 4 - Instruction 18 : le nom ne doit pas être vide
    public void setName(String name) {
        if (name == null || name.trim().isEmpty())
            throw new IllegalArgumentException("Le nom du zoo ne peut pas etre vide.");
        this.name = name;
    }

    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }

    public int getNbrCages()    { return nbrCages; }
    public int getAnimalCount() { return animalCount; }

    // -------------------------------------------------------
    // PROSIT 3 - Instruction 15 : isZooFull()
    // -------------------------------------------------------
    public boolean isZooFull() {
        return animalCount >= nbrCages;
    }

    // -------------------------------------------------------
    // PROSIT 3 - Instruction 15 : getBiggerZoo()
    // -------------------------------------------------------
    public Zoo getBiggerZoo(Zoo other) {
        return (this.animalCount >= other.animalCount) ? this : other;
    }

    // -------------------------------------------------------
    // PROSIT 3 - Instruction 10 : addAnimal()
    // PROSIT 3 - Instruction 12 : unicité + capacité maximale
    // PROSIT 4 - Instruction 17 : utilise isZooFull()
    // -------------------------------------------------------
    public boolean addAnimal(Animal animal) {
        if (isZooFull())                       return false;
        if (findAnimal(animal.getName()) >= 0) return false;
        animals[animalCount++] = animal;
        return true;
    }

    // -------------------------------------------------------
    // PROSIT 3 - Instruction 11 : displayAnimals()
    // -------------------------------------------------------
    public void displayAnimals() {
        System.out.println("=== Animaux dans " + name + " ===");
        for (int i = 0; i < animalCount; i++) {
            System.out.println("  " + animals[i]);
        }
        System.out.println("Total : " + animalCount + " animal(s)");
    }

    // -------------------------------------------------------
    // PROSIT 3 - Instruction 11 : findAnimal()
    // -------------------------------------------------------
    public int findAnimal(String name) {
        for (int i = 0; i < animalCount; i++) {
            if (animals[i].getName().equalsIgnoreCase(name)) return i;
        }
        return -1;
    }

    // -------------------------------------------------------
    // PROSIT 3 - Instruction 13 : removeAnimal()
    // -------------------------------------------------------
    public boolean removeAnimal(String name) {
        int index = findAnimal(name);
        if (index < 0) return false;
        for (int i = index; i < animalCount - 1; i++) {
            animals[i] = animals[i + 1];
        }
        animals[--animalCount] = null;
        return true;
    }

    // PROSIT 2 - Instruction 8 : displayZoo()
    public void displayZoo() {
        System.out.println("Zoo : " + name + " | Ville : " + city +
                " | Cages : " + nbrCages);
    }

    // PROSIT 2 - Instruction 9 : toString()
    @Override
    public String toString() {
        return "Zoo [name=" + name + ", city=" + city +
                ", nbrCages=" + nbrCages + ", animals=" + animalCount + "]";
    }
}