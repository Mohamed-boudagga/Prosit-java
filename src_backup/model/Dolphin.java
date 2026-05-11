package model;

// =====================================================
// PROSIT 5 - Instruction 20 : classe Dolphin
// PROSIT 5 - Instruction 22 : constructeur paramétré
// PROSIT 5 - Instruction 23 : toString()
// PROSIT 5 - Instruction 24 : redéfinition de swim()
// =====================================================
public class Dolphin extends Aquatic {

    protected float swimmingSpeed;

    // Constructeur par défaut
    public Dolphin() {}

    // Constructeur paramétré
    public Dolphin(String name, int age, String habitat, float swimmingSpeed) {
        super("Mammal", name, age, true, habitat);
        this.swimmingSpeed = swimmingSpeed;
    }

    public float getSwimmingSpeed() { return swimmingSpeed; }
    public void setSwimmingSpeed(float swimmingSpeed) { this.swimmingSpeed = swimmingSpeed; }

    // PROSIT 5 - Instruction 24 : redéfinition
    @Override
    public void swim() {
        System.out.println("This dolphin is swimming.");
    }

    // PROSIT 5 - Instruction 23
    @Override
    public String toString() {
        return super.toString() + ", swimmingSpeed=" + swimmingSpeed + " km/h";
    }
}