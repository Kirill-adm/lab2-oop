package exceptions;

public class IncorrectRadiusException extends IllegalArgumentException {
    public IncorrectRadiusException(String message) {
        super(message);
    }

    public IncorrectRadiusException() {
    }
}
