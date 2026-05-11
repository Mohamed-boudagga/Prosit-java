package model;

import interfaces.Carnivore;
import enums.Food;

public class Aquatic extends Animal implements Carnivore<Food> {

    protected String habitat;

    public Aquatic() {}

    public Aquatic(String family, String name, int age, boolean isMammal, String habitat) {
        super(family, name, age, isMammal);
        this.habitat = habitat;
    }

    public String getHabitat() { return habitat; }
    public void setHabitat(String habitat) { this.habitat = habitat; }

    public void swim() {
        System.out.println("This aquatic animal is swimming.");
    }

    @Override
    public void eatMeat(Food meat) {
        System.out.println(getName() + " (Aquatic) eats meat : " + meat);
    }

    @Override
    public String toString() {
        return super.toString() + ", habitat=" + habitat;
    }
}
