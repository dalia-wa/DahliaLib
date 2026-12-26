package tree;

public class DahliaBinaryTree<T extends Comparable<T>> {

    private static class Node<T> {
        T data;
        Node<T> left;
        Node<T> right;

        Node(T data) {
            this.data = data;
            this.left = null;
            this.right = null;
        }
    }

    private Node<T> root;
    private int size;

    public DahliaBinaryTree() {
        this.root = null;
        this.size = 0;
    }

    public boolean insert(T data) {
        if (data == null) {
            throw new IllegalArgumentException("Data tidak boleh null!");
        }
        if (root == null) {
            root = new Node<>(data);
            size++;
            return true;
        }
        int sebelum = size;
        root = insertRec(root, data);
        return size > sebelum;
    }

    private Node<T> insertRec(Node<T> curr, T data) {
        if (curr == null) {
            size++;
            return new Node<>(data);
        }
        int cmp = data.compareTo(curr.data);
        if (cmp < 0) {
            curr.left = insertRec(curr.left, data);
        } else if (cmp > 0) {
            curr.right = insertRec(curr.right, data);
        }
        return curr;
    }

    public boolean contains(T target) {
        if (target == null) {
            return false;
        }
        return containsRec(root, target);
    }

    private boolean containsRec(Node<T> curr, T target) {
        if (curr == null) {
            return false;
        }
        int cmp = target.compareTo(curr.data);
        if (cmp == 0) {
            return true;
        } else if (cmp < 0) {
            return containsRec(curr.left, target);
        } else {
            return containsRec(curr.right, target);
        }
    }

    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return root == null;
    }

    public void printPreorder() {
        StringBuilder sb = new StringBuilder("Preorder : ");
        preorderRec(root, sb);
        System.out.println(sb.toString().trim());
    }

    private void preorderRec(Node<T> curr, StringBuilder sb) {
        if (curr == null) return;
        sb.append(curr.data).append(" ");
        preorderRec(curr.left, sb);
        preorderRec(curr.right, sb);
    }

    public void printInorder() {
        StringBuilder sb = new StringBuilder("Inorder  : ");
        inorderRec(root, sb);
        System.out.println(sb.toString().trim());
    }

    private void inorderRec(Node<T> curr, StringBuilder sb) {
        if (curr == null) return;
        inorderRec(curr.left, sb);
        sb.append(curr.data).append(" ");
        inorderRec(curr.right, sb);
    }

    public void printPostorder() {
        StringBuilder sb = new StringBuilder("Postorder: ");
        postorderRec(root, sb);
        System.out.println(sb.toString().trim());
    }

    private void postorderRec(Node<T> curr, StringBuilder sb) {
        if (curr == null) return;
        postorderRec(curr.left, sb);
        postorderRec(curr.right, sb);
        sb.append(curr.data).append(" ");
    }
}