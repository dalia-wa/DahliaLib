package stack;

public class EmptyStackException extends RuntimeException {

    public EmptyStackException() {
        super("Stack masih kosong!");
    }

    public EmptyStackException(String message) {
        super(message);
    }
}