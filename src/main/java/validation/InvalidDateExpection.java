package validation;

public class InvalidDateExpection extends RuntimeException {
    public InvalidDateExpection(String message) {
        super(message);
    }
}
