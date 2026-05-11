package model;

import interfaces.Omnivore;
import enums.Food;

public class Terrestrial extends Animal implements Omnivore<Food> {

    protected int nbrLegs;

    public Terrestrial() {}

    public Terrestrial(String family, String name, int age, boolean isMammal, int nbrLegs) {
        super(family, name, age, isMammal);
        this.nbrLegs = nbrLegs;
    }

    public int getNbrLegs() { return nbrLegs; }
    public void setNbrLegs(int nbrLegs) { this.nbrLegs = nbrLegs; }

    @Override
    public void eatMeat(Food meat) {
        System.out.println(getName() + " (Terrestrial) eats meat : " + meat);
    }

    @Override
    public void eatPlant(Food plant) {
        System.out.println(getName() + " (Terrestrial) eats plant : " + plant);
    }

    @Override
    public void eatPlantAndMeet(Food food) {
        System.out.println(getName() + " (Terrestrial) eats both : " + food);
    }

    @Override
    public String toString() {
        return super.toString() + ", nbrLegs=" + nbrLegs;
    }
}
