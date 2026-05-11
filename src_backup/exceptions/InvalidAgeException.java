package exceptions;

// PROSIT 7 - Instruction 34
public class InvalidAgeException extends Exception {

    public InvalidAgeException() {
        super("Age invalide : l'age ne peut pas etre negatif.");
    }

    public InvalidAgeException(String message) {
        super(message);
    }
}