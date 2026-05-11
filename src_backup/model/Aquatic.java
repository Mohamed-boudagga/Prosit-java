package model;

import interfaces.Carnivore;
import enums.Food;

// =====================================================
// PROSIT 5  - Instruction 20 : classe Aquatic
// PROSIT 5  - Instruction 22 : constructeur paramétré
// PROSIT 5  - Instruction 23 : toString()
// PROSIT 5  - Instruction 24 : swim()
// PROSIT 8  - Instruction 37 : implémente Carnivore<Food>
// =====================================================
public class Aquatic extends Animal implements Carnivore<Food> {

    protected String habitat;

    // Constructeur par défaut
    public Aquatic() {}

    // Constructeur paramétré
    public Aquatic(String family, String name, int age, boolean isMammal, String habitat) {
        super(family, name, age, isMammal);
        this.habitat = habitat;
    }

    public String getHabitat() { return habitat; }
    public void setHabitat(String habitat) { this.habitat = habitat; }

    // PROSIT 5 - Instruction 24
    public void swim() {
        System.out.println("This aquatic animal is swimming.");
    }

    // PROSIT 8 - Instruction 37
    @Override
    public void eatMeat(Food meat) {
        System.out.println(getName() + " (Aquatic) eats meat : " + meat);
    }

    // PROSIT 5 - Instruction 23
    @Override
    public String toString() {
        return super.toString() + ", habitat=" + habitat;
    }
}