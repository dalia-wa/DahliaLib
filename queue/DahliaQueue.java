package queue;

public class DahliaQueue<T> {

    private static class Node<T> {
        T data;
        Node<T> next;

        Node(T data) {
            this.data = data;
            this.next = null;
        }
    }

    private Node<T> front;
    private Node<T> rear;
    private int size;

    public DahliaQueue() {
        this.front = null;
        this.rear = null;
        this.size = 0;
    }

    public void enqueue(T data) {
        Node<T> baru = new Node<>(data);
        if (isEmpty()) {
            front = rear = baru;
        } else {
            rear.next = baru;
            rear = baru;
        }
        size++;
    }

    public T dequeue() {
        if (isEmpty()) {
            throw new EmptyQueueException("Tidak bisa dequeue: Queue masih kosong!");
        }
        T dataKeluar = front.data;
        front = front.next;
        if (front == null) {
            rear = null;
        }
        size--;
        return dataKeluar;
    }

    public T peek() {
        if (isEmpty()) {
            throw new EmptyQueueException("Tidak bisa peek: Queue masih kosong!");
        }
        return front.data;
    }

    public boolean isEmpty() {
        return front == null;
    }

    public int size() {
        return size;
    }

    public void display() {
        if (isEmpty()) {
            System.out.println("[Queue Kosong]");
            return;
        }
        StringBuilder sb = new StringBuilder("FRONT -> ");
        Node<T> current = front;
        while (current != null) {
            sb.append(current.data);
            if (current.next != null) {
                sb.append(" <- ");
            }
            current = current.next;
        }
        sb.append(" <- REAR");
        System.out.println(sb.toString());
    }
}
