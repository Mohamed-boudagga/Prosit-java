package model;

import exceptions.InvalidAgeException;
import exceptions.ZooFullException;

public class ZooWithExceptions {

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
