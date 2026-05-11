package exceptions;

public class InvalidAgeException extends Exception {

    public InvalidAgeException() {
        super("Age invalide : l'age ne peut pas etre negatif.");
    }

    public InvalidAgeException(String message) {
        super(message);
    }
}
