package model;

// =====================================================
// PROSIT 5 - Instruction 20 : classe Penguin
// PROSIT 5 - Instruction 22 : constructeur paramétré
// PROSIT 5 - Instruction 23 : toString()
// =====================================================
public class Penguin extends Aquatic {

    protected float swimmingDepth;

    // Constructeur par défaut
    public Penguin() {}

    // Constructeur paramétré
    public Penguin(String name, int age, String habitat, float swimmingDepth) {
        super("Bird", name, age, false, habitat);
        this.swimmingDepth = swimmingDepth;
    }

    public float getSwimmingDepth() { return swimmingDepth; }
    public void setSwimmingDepth(float swimmingDepth) { this.swimmingDepth = swimmingDepth; }

    // PROSIT 5 - Instruction 23
    @Override
    public String toString() {
        return super.toString() + ", swimmingDepth=" + swimmingDepth + " m";
    }
}