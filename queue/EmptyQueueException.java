package queue;

public class EmptyQueueException extends RuntimeException {

    public EmptyQueueException() {
        super("Queue masih kosong!");
    }

    public EmptyQueueException(String message) {
        super(message);
    }
}
