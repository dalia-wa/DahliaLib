# DahliaLib

**DahliaLib** adalah *library* Java buatan sendiri yang mengimplementasikan berbagai struktur data dan algoritma dasar secara manual (murni menggunakan *linked node* dan *array* tanpa bergantung pada koleksi bawaan `java.util`).

---

## Identitas Pembuat

* **Nama:** Dahlia Wahyuni
* **NIM:** F1D02510047
* **Program Studi:** Teknik Informatika (Kelas 3A)
* **Mata Kuliah:** Algoritma dan Struktur Data

---

## Tentang Proyek & Tujuan

Proyek ini dibuat untuk memahami cara kerja internal dari struktur data dan algoritma fundamental di balik layar. Dengan membangun semuanya dari nol—mulai dari manajemen *pointer/node*, penanganan *exception* kustom, hingga algoritma pengurutan dan penelusuran graf—proyek ini menjadi sarana latihan sekaligus *library* sederhana yang siap digunakan untuk demo atau pengembangan lebih lanjut.

---

## Struktur Direktori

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

Penjelasan Singkat Modul
1. LinkedList (DahliaLinkedList)
Implementasi singly linked list generik berbasis inner class Node. Mendukung penambahan elemen di awal (addFirst) dan di akhir (addLast), penghapusan elemen pertama (removeFirst), pengecekan ukuran (size), serta menampilkan isi list (display).

2. stack (DahliaStack & EmptyStackException)
Implementasi struktur data Stack dengan prinsip LIFO (Last In, First Out) berbasis linked node. Dilengkapi operasi push, pop, peek, isEmpty, size, dan display. Jika pop() atau peek() dipanggil saat kosong, akan melempar custom exception EmptyStackException.

3. queue (DahliaQueue & EmptyQueueException)
Implementasi struktur data Queue dengan prinsip FIFO (First In, First Out) menggunakan pointer front dan rear. Mendukung operasi enqueue, dequeue, peek, isEmpty, size, dan display, serta dilengkapi custom exception EmptyQueueException saat antrean kosong.

4. sorting
Berisi enam algoritma pengurutan untuk array bertipe int:

BubbleSort: Membandingkan dan menukar elemen bersebelahan secara berulang hingga terurut (dilengkapi optimasi berhenti lebih awal jika tidak ada pertukaran).

SelectionSort: Mencari elemen terkecil di bagian belum terurut lalu menempatkannya di posisi depan.

InsertionSort: Menyisipkan setiap elemen ke posisi yang tepat pada bagian array yang sudah terurut.

ShellSort: Pengembangan dari Insertion Sort yang membandingkan elemen dengan jarak (gap) yang terus mengecil.

MergeSort: Menggunakan pendekatan divide and conquer dengan membagi array menjadi dua bagian lalu menggabungkannya kembali secara terurut.

QuickSort: Menggunakan pendekatan divide and conquer dengan memilih sebuah pivot untuk mempartisi elemen yang lebih kecil dan lebih besar.

5. tree (DahliaBinaryTree)
Implementasi Binary Search Tree (BST) generik (Comparable) berbasis node dengan cabang left dan right. Mendukung penyisipan data (insert), pencarian (contains), pengecekan ukuran (size), serta tiga jenis penelusuran (traversal): Preorder, Inorder, dan Postorder.

6. graph (DahliaGraph)
Implementasi struktur data Graph menggunakan adjacency list (dengan inner class Vertex dan GraphEdge). Mendukung graf berarah (directed) maupun tak berarah (undirected) dengan bobot (weight) pada tiap edge. Fitur utamanya meliputi addVertex, addEdge, hasEdge, display, dan penelusuran BFS (Breadth-First Search) yang menggunakan antrean buatan sendiri.

7. Main.java
Titik masuk utama program (entry point) yang mengimpor dan mendemonstrasikan seluruh modul di atas secara berurutan.

Cara Compile dan Menjalankan
Buka terminal di dalam folder DahliaLib, lalu jalankan perintah berikut (Windows):
javac -d build Main.java LinkedList\DahliaLinkedList.java stack\EmptyStackException.java stack\DahliaStack.java graph\DahliaGraph.java queue\EmptyQueueException.java queue\DahliaQueue.java sorting\BubbleSort.java sorting\SelectionSort.java sorting\InsertionSort.java sorting\ShellSort.java sorting\MergeSort.java sorting\QuickSort.java tree\DahliaBinaryTree.java
java -cp build Main

Status Pengembangan
[x] LinkedList

[x] stack

[x] queue

[x] sorting (6 algoritma)

[x] tree

[x] graph

[x] Main.java (Demo terintegrasi)
