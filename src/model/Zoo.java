package model;

public class Zoo {

    public static final int MAX_CAGES = 25;

    private String   name;
    private String   city;
    private int      nbrCages;
    private Animal[] animals;
    private int      animalCount;

    public Zoo() {
        this.nbrCages    = MAX_CAGES;
        this.animals     = new Animal[MAX_CAGES];
        this.animalCount = 0;
    }

    public Zoo(String name, String city) {
        setName(name);
        this.city        = city;
        this.nbrCages    = MAX_CAGES;
        this.animals     = new Animal[MAX_CAGES];
        this.animalCount = 0;
    }

    public String getName() { return name; }

    public void setName(String name) {
        if (name == null || name.trim().isEmpty())
            throw new IllegalArgumentException("Le nom du zoo ne peut pas etre vide.");
        this.name = name;
    }

    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }

    public int getNbrCages()    { return nbrCages; }
    public int getAnimalCount() { return animalCount; }

    public boolean isZooFull() {
        return animalCount >= nbrCages;
    }

    public Zoo getBiggerZoo(Zoo other) {
        return (this.animalCount >= other.animalCount) ? this : other;
    }

    public boolean addAnimal(Animal animal) {
        if (isZooFull())                       return false;
        if (findAnimal(animal.getName()) >= 0) return false;
        animals[animalCount++] = animal;
        return true;
    }

    public void displayAnimals() {
        System.out.println("=== Animaux dans " + name + " ===");
        for (int i = 0; i < animalCount; i++) {
            System.out.println("  " + animals[i]);
        }
        System.out.println("Total : " + animalCount + " animal(s)");
    }

    public int findAnimal(String name) {
        for (int i = 0; i < animalCount; i++) {
            if (animals[i].getName().equalsIgnoreCase(name)) return i;
        }
        return -1;
    }

    public boolean removeAnimal(String name) {
        int index = findAnimal(name);
        if (index < 0) return false;
        for (int i = index; i < animalCount - 1; i++) {
            animals[i] = animals[i + 1];
        }
        animals[--animalCount] = null;
        return true;
    }

    public void displayZoo() {
        System.out.println("Zoo : " + name + " | Ville : " + city +
                " | Cages : " + nbrCages);
    }

    @Override
    public String toString() {
        return "Zoo [name=" + name + ", city=" + city +
                ", nbrCages=" + nbrCages + ", animals=" + animalCount + "]";
    }
}
