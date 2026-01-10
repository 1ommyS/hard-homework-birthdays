package validation;

public class InvalidNameExpection extends RuntimeException {
    public InvalidNameExpection(String message) {
        super(message);
    }
}
