package model;

public class Penguin extends Aquatic {

    protected float swimmingDepth;

    public Penguin() {}

    public Penguin(String name, int age, String habitat, float swimmingDepth) {
        super("Bird", name, age, false, habitat);
        this.swimmingDepth = swimmingDepth;
    }

    public float getSwimmingDepth() { return swimmingDepth; }
    public void setSwimmingDepth(float swimmingDepth) { this.swimmingDepth = swimmingDepth; }

    @Override
    public String toString() {
        return super.toString() + ", swimmingDepth=" + swimmingDepth + " m";
    }
}
