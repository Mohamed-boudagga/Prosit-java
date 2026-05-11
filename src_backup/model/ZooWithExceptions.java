package model;

import exceptions.InvalidAgeException;
import exceptions.ZooFullException;

// =====================================================
// PROSIT 7 - Instructions 32-34
// =====================================================
public class ZooWithExceptions {

    // Réduit à 3 pour tester le débordement (Instruction 33)
    private static final int MAX_CAGES = 3;

    private String   name;
    private String   city;
    private int      nbrCages;
    private Animal[] animals;
    private int      animalCount;

    public ZooWithExceptions(String name, String city) {
        this.name        = name;
        this.city        = city;
        this.nbrCages    = MAX_CAGES;
        this.animals     = new Animal[MAX_CAGES];
        this.animalCount = 0;
    }

    public int getAnimalCount() { return animalCount; }

    // PROSIT 7 - Instruction 32 : void (plus boolean)
    // PROSIT 7 - Instruction 33 : lève ZooFullException
    // PROSIT 7 - Instruction 34 : lève InvalidAgeException
    public void addAnimal(Animal animal) throws ZooFullException, InvalidAgeException {
        if (animal.getAge() < 0)        throw new InvalidAgeException();
        if (animalCount >= nbrCages)    throw new ZooFullException();
        animals[animalCount++] = animal;
    }

    @Override
    public String toString() {
        return "Zoo [" + name + ", " + city + ", animaux=" + animalCount + "/" + nbrCages + "]";
    }
}