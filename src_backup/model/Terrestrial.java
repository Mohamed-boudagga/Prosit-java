package model;

import interfaces.Omnivore;
import enums.Food;

// =====================================================
// PROSIT 5 - Instruction 20 : classe Terrestrial
// PROSIT 5 - Instruction 22 : constructeur paramétré
// PROSIT 5 - Instruction 23 : toString()
// PROSIT 8 - Instruction 37 : implémente Omnivore<Food>
// =====================================================
public class Terrestrial extends Animal implements Omnivore<Food> {

    protected int nbrLegs;

    // Constructeur par défaut
    public Terrestrial() {}

    // Constructeur paramétré
    public Terrestrial(String family, String name, int age, boolean isMammal, int nbrLegs) {
        super(family, name, age, isMammal);
        this.nbrLegs = nbrLegs;
    }

    public int getNbrLegs() { return nbrLegs; }
    public void setNbrLegs(int nbrLegs) { this.nbrLegs = nbrLegs; }

    // PROSIT 8 - Instruction 37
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

    // PROSIT 5 - Instruction 23
    @Override
    public String toString() {
        return super.toString() + ", nbrLegs=" + nbrLegs;
    }
}