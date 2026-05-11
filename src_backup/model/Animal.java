package model;

// =====================================================
// PROSIT 2 - Instruction 5 : Création de la classe Animal
// PROSIT 4 - Instruction 18 : Encapsulation des attributs
// =====================================================
public class Animal {

    private String  family;
    private String  name;
    private int     age;
    private boolean isMammal;

    // Constructeur par défaut
    public Animal() {}

    // PROSIT 2 - Instruction 6 : Constructeur paramétré
    public Animal(String family, String name, int age, boolean isMammal) {
        this.family   = family;
        this.name     = name;
        setAge(age);
        this.isMammal = isMammal;
    }

    // ---------- Getters & Setters ----------

    public String getFamily() { return family; }
    public void setFamily(String family) { this.family = family; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public int getAge() { return age; }
    // PROSIT 4 - Instruction 18 : un animal ne peut pas avoir un âge négatif
    public void setAge(int age) {
        if (age < 0)
            throw new IllegalArgumentException("L'age ne peut pas etre negatif.");
        this.age = age;
    }

    public boolean isMammal() { return isMammal; }
    public void setMammal(boolean isMammal) { this.isMammal = isMammal; }

    // PROSIT 2 - Instruction 9 : toString()
    @Override
    public String toString() {
        return "Animal [name=" + name + ", family=" + family +
                ", age=" + age + ", isMammal=" + isMammal + "]";
    }
}