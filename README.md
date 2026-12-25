# DahliaLib

**DahliaLib** is a custom Java library that implements fundamental data structures and algorithms from scratch—built purely with linked nodes and arrays without relying on built-in `java.util` collections.

---

## Author

* **Name:** Dahlia Wahyuni
* **Student ID (NIM):** F1D02510047
* **Major:** Informatics Engineering (Class 3A)
* **Course:** Algorithms and Data Structures

---

## About the Project & Purpose

This project was created to deeply understand how fundamental data structures and algorithms work under the hood. By implementing everything manually—from pointer/node management and custom exception handling to sorting algorithms and graph traversal—this repository serves both as a learning foundation and a clean, modular library ready for demonstrations or further expansion.

---

## Directory Structure

```text
DahliaLib/
├── Main.java
├── LinkedList/
│   └── DahliaLinkedList.java
├── stack/
│   ├── EmptyStackException.java
│   └── DahliaStack.java
├── queue/
│   ├── EmptyQueueException.java
│   └── DahliaQueue.java
├── sorting/
│   ├── BubbleSort.java
│   ├── SelectionSort.java
│   ├── InsertionSort.java
│   ├── ShellSort.java
│   ├── MergeSort.java
│   └── QuickSort.java
├── tree/
│   └── DahliaBinaryTree.java
├── graph/
│   └── DahliaGraph.java
├── build/
├── .gitignore
└── README.md

Module Overview
1. LinkedList (DahliaLinkedList)
A generic singly linked list built using an inner Node class. Supports inserting elements at the beginning (addFirst) and end (addLast), removing the first element (removeFirst), checking the list size (size), and printing all elements (display).

2. stack (DahliaStack & EmptyStackException)
A Stack implementation following the LIFO (Last In, First Out) principle using linked nodes. Includes push, pop, peek, isEmpty, size, and display. Throws a custom EmptyStackException if pop() or peek() is called on an empty stack.

3. queue (DahliaQueue & EmptyQueueException)
A Queue implementation following the FIFO (First In, First Out) principle using front and rear pointers. Includes enqueue, dequeue, peek, isEmpty, size, and display. Throws a custom EmptyQueueException when attempting to access or remove from an empty queue.

4. sorting
Contains six sorting algorithms for integer arrays (int[]):

BubbleSort: Repeatedly compares and swaps adjacent elements until sorted, with an early-exit optimization when no swaps occur.

SelectionSort: Finds the minimum element from the unsorted portion and places it at the front.

InsertionSort: Inserts each element into its correct position within the already sorted portion of the array.

ShellSort: A generalized version of Insertion Sort that compares elements separated by a shrinking gap.

MergeSort: A divide-and-conquer algorithm that splits the array into halves and merges them back in sorted order.

QuickSort: A divide-and-conquer algorithm that partitions elements around a chosen pivot.

5. tree (DahliaBinaryTree)
A generic Binary Search Tree (BST) (Comparable) built with left and right child nodes. Supports insert, contains, size, isEmpty, and three traversal methods: Preorder, Inorder, and Postorder.

6. graph (DahliaGraph)
A Graph implementation using an adjacency list (via inner Vertex and GraphEdge classes). Supports both directed and undirected weighted graphs. Key operations include addVertex, addEdge, hasEdge, display, and BFS (Breadth-First Search) powered by a custom array-based queue.

7. Main.java
The entry point of the project that imports and demonstrates every module sequentially.

How to Compile and Run
Open a terminal inside the DahliaLib directory and run (Windows):

javac -d build Main.java LinkedList\DahliaLinkedList.java stack\EmptyStackException.java stack\DahliaStack.java graph\DahliaGraph.java queue\EmptyQueueException.java queue\DahliaQueue.java sorting\BubbleSort.java sorting\SelectionSort.java sorting\InsertionSort.java sorting\ShellSort.java sorting\MergeSort.java sorting\QuickSort.java tree\DahliaBinaryTree.java
java -cp build Main

Development Status
[x] LinkedList

[x] stack

[x] queue

[x] sorting (6 algorithms)

[x] tree

[x] graph

[x] Main.java (Integrated demo)
