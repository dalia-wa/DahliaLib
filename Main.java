import LinkedList.DahliaLinkedList;
import graph.DahliaGraph;
import queue.DahliaQueue;
import sorting.BubbleSort;
import sorting.InsertionSort;
import sorting.MergeSort;
import sorting.QuickSort;
import sorting.SelectionSort;
import sorting.ShellSort;
import stack.DahliaStack;
import tree.DahliaBinaryTree;

public class Main {

    public static void main(String[] args) {
        System.out.println("=================================");
        System.out.println("     DEMO DAHLIA LIBRARY");
        System.out.println("=================================");

        demoLinkedList();
        demoStack();
        demoGraph();
        demoQueue();
        demoSorting();
        demoTree();
    }

    private static void demoLinkedList() {
        System.out.println("\n--- 1. Demo LinkedList ---");
        DahliaLinkedList<String> list = new DahliaLinkedList<>();

        list.addLast("B");
        list.addLast("C");
        list.addFirst("A");
        System.out.print("Isi list awal: ");
        list.display();

        System.out.println("Ukuran list: " + list.size());
        System.out.println("Hapus elemen pertama: " + list.removeFirst());

        System.out.print("Isi list setelah removeFirst: ");
        list.display();
    }

    private static void demoStack() {
        System.out.println("\n--- 2. Demo Stack ---");
        DahliaStack<Integer> stack = new DahliaStack<>();

        stack.push(10);
        stack.push(20);
        stack.push(30);
        System.out.print("Isi stack awal: ");
        stack.display();

        System.out.println("Elemen paling atas (peek): " + stack.peek());
        System.out.println("Ambil elemen teratas (pop): " + stack.pop());

        System.out.print("Isi stack setelah pop: ");
        stack.display();
        System.out.println("Ukuran stack: " + stack.size());
    }

    private static void demoGraph() {
        System.out.println("\n--- 3. Demo Graph ---");
        DahliaGraph<String> graph = new DahliaGraph<>(false);

        graph.addVertex("A");
        graph.addVertex("B");
        graph.addVertex("C");
        graph.addVertex("D");

        graph.addEdge("A", "B", 2);
        graph.addEdge("A", "C", 5);
        graph.addEdge("B", "D", 1);
        graph.addEdge("C", "D", 3);

        System.out.println("Daftar adjacency graph:");
        graph.display();

        System.out.println("Jumlah vertex: " + graph.vertexCount() + ", jumlah edge: " + graph.edgeCount());
        graph.bfs("A");
    }

    private static void demoQueue() {
        System.out.println("\n--- 4. Demo Queue ---");
        DahliaQueue<String> queue = new DahliaQueue<>();

        queue.enqueue("Pertama");
        queue.enqueue("Kedua");
        queue.enqueue("Ketiga");
        System.out.print("Isi queue awal: ");
        queue.display();

        System.out.println("Elemen terdepan (peek): " + queue.peek());
        System.out.println("Keluar dari antrean (dequeue): " + queue.dequeue());

        System.out.print("Isi queue setelah dequeue: ");
        queue.display();
        System.out.println("Ukuran queue: " + queue.size());
    }

    private static void demoSorting() {
        System.out.println("\n--- 5. Demo Sorting ---");
        int[] dataAwal = {64, 25, 12, 22, 11, 90, 34};
        System.out.print("Data awal: ");
        printArray(dataAwal);

        int[] bubbleArr = copyArray(dataAwal);
        BubbleSort.sort(bubbleArr);
        System.out.print("BubbleSort   : ");
        printArray(bubbleArr);

        int[] selectionArr = copyArray(dataAwal);
        SelectionSort.sort(selectionArr);
        System.out.print("SelectionSort: ");
        printArray(selectionArr);

        int[] insertionArr = copyArray(dataAwal);
        InsertionSort.sort(insertionArr);
        System.out.print("InsertionSort: ");
        printArray(insertionArr);

        int[] shellArr = copyArray(dataAwal);
        ShellSort.sort(shellArr);
        System.out.print("ShellSort    : ");
        printArray(shellArr);

        int[] mergeArr = copyArray(dataAwal);
        MergeSort.sort(mergeArr);
        System.out.print("MergeSort    : ");
        printArray(mergeArr);

        int[] quickArr = copyArray(dataAwal);
        QuickSort.sort(quickArr);
        System.out.print("QuickSort    : ");
        printArray(quickArr);
    }

    private static void demoTree() {
        System.out.println("\n--- 6. Demo Binary Tree ---");
        DahliaBinaryTree<Integer> tree = new DahliaBinaryTree<>();

        int[] nilai = {50, 30, 70, 20, 40, 60, 80};
        for (int n : nilai) {
            tree.insert(n);
        }

        System.out.println("Jumlah node: " + tree.size());
        tree.printPreorder();
        tree.printInorder();
        tree.printPostorder();
        System.out.println("Cari 40: " + tree.contains(40));
        System.out.println("Cari 99: " + tree.contains(99));
    }

    private static int[] copyArray(int[] src) {
        int[] dest = new int[src.length];
        for (int i = 0; i < src.length; i++) {
            dest[i] = src[i];
        }
        return dest;
    }

    private static void printArray(int[] arr) {
        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < arr.length; i++) {
            sb.append(arr[i]);
            if (i < arr.length - 1) {
                sb.append(", ");
            }
        }
        sb.append("]");
        System.out.println(sb.toString());
    }
}