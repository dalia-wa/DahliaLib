package stack;

public class DahliaStack<T> {

    private static class Node<T> {
        T data;
        Node<T> next;

        Node(T data) {
            this.data = data;
            this.next = null;
        }
    }

    private Node<T> top;
    private int size;

    public DahliaStack() {
        this.top = null;
        this.size = 0;
    }

    public void push(T data) {
        Node<T> baru = new Node<>(data);
        baru.next = top;
        top = baru;
        size++;
    }

    public T pop() {
        if (isEmpty()) {
            throw new EmptyStackException("Tidak bisa pop: Stack masih kosong!");
        }
        T dataTerambil = top.data;
        top = top.next;
        size--;
        return dataTerambil;
    }

    public T peek() {
        if (isEmpty()) {
            throw new EmptyStackException("Tidak bisa peek: Stack masih kosong!");
        }
        return top.data;
    }

    public boolean isEmpty() {
        return top == null;
    }

    public int size() {
        return size;
    }

    public void display() {
        if (isEmpty()) {
            System.out.println("[Stack Kosong]");
            return;
        }
        StringBuilder sb = new StringBuilder("TOP -> ");
        Node<T> current = top;
        while (current != null) {
            sb.append(current.data);
            if (current.next != null) {
                sb.append(" | ");
            }
            current = current.next;
        }
        System.out.println(sb.toString());
    }
}