package exceptions;

public class IncorrectHeightException extends IllegalArgumentException {
    public IncorrectHeightException(String message) {
        super(message);
    }

    public IncorrectHeightException() {
    }
}
