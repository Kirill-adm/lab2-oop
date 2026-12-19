package exceptions;

public class IncorrectSideException extends IllegalArgumentException {
    public IncorrectSideException(String message) {
        super(message);
    }

    public IncorrectSideException() {
    }
}
