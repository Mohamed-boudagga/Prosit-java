package interfaces;

// PROSIT 8 - Instruction 35
public interface Omnivore<T> extends Carnivore<T>, Herbivore<T> {
    void eatPlantAndMeet(T food);
}