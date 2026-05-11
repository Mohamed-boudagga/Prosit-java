package model;

public class Dolphin extends Aquatic {

    protected float swimmingSpeed;

    public Dolphin() {}

    public Dolphin(String name, int age, String habitat, float swimmingSpeed) {
        super("Mammal", name, age, true, habitat);
        this.swimmingSpeed = swimmingSpeed;
    }

    public float getSwimmingSpeed() { return swimmingSpeed; }
    public void setSwimmingSpeed(float swimmingSpeed) { this.swimmingSpeed = swimmingSpeed; }

    @Override
    public void swim() {
        System.out.println("This dolphin is swimming.");
    }

    @Override
    public String toString() {
        return super.toString() + ", swimmingSpeed=" + swimmingSpeed + " km/h";
    }
}
