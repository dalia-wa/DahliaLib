package graph;

public class DahliaGraph<T> {

    private static class GraphEdge<T> {
        T tujuan;
        int bobot;
        GraphEdge<T> next;

        GraphEdge(T tujuan, int bobot, GraphEdge<T> next) {
            this.tujuan = tujuan;
            this.bobot = bobot;
            this.next = next;
        }
    }

    private static class Vertex<T> {
        T data;
        GraphEdge<T> headEdge;
        Vertex<T> next;

        Vertex(T data, Vertex<T> next) {
            this.data = data;
            this.headEdge = null;
            this.next = next;
        }
    }

    private Vertex<T> headVertex;
    private int vertexCount;
    private int edgeCount;
    private final boolean directed;

    public DahliaGraph(boolean directed) {
        this.headVertex = null;
        this.vertexCount = 0;
        this.edgeCount = 0;
        this.directed = directed;
    }

    public boolean addVertex(T data) {
        if (findVertex(data) != null) {
            return false;
        }
        headVertex = new Vertex<>(data, headVertex);
        vertexCount++;
        return true;
    }

    public boolean addEdge(T asal, T tujuan, int bobot) {
        Vertex<T> vAsal = findVertex(asal);
        Vertex<T> vTujuan = findVertex(tujuan);
        if (vAsal == null || vTujuan == null) {
            throw new IllegalArgumentException("Vertex asal atau tujuan belum ada di graph!");
        }
        if (hasEdge(asal, tujuan)) {
            return false;
        }

        vAsal.headEdge = new GraphEdge<>(tujuan, bobot, vAsal.headEdge);
        edgeCount++;

        if (!directed && !asal.equals(tujuan)) {
            vTujuan.headEdge = new GraphEdge<>(asal, bobot, vTujuan.headEdge);
        }
        return true;
    }

    public boolean hasEdge(T asal, T tujuan) {
        Vertex<T> vAsal = findVertex(asal);
        if (vAsal == null) {
            return false;
        }
        GraphEdge<T> curr = vAsal.headEdge;
        while (curr != null) {
            if (curr.tujuan.equals(tujuan)) {
                return true;
            }
            curr = curr.next;
        }
        return false;
    }

    public int vertexCount() {
        return vertexCount;
    }

    public int edgeCount() {
        return edgeCount;
    }

    public void display() {
        if (headVertex == null) {
            System.out.println("[Graph Kosong]");
            return;
        }
        Vertex<T> vCurr = headVertex;
        while (vCurr != null) {
            StringBuilder sb = new StringBuilder();
            sb.append(vCurr.data).append(" -> ");
            GraphEdge<T> eCurr = vCurr.headEdge;
            if (eCurr == null) {
                sb.append("(tidak ada edge)");
            } else {
                while (eCurr != null) {
                    sb.append("[").append(eCurr.tujuan).append(" (w=").append(eCurr.bobot).append(")]");
                    if (eCurr.next != null) {
                        sb.append(", ");
                    }
                    eCurr = eCurr.next;
                }
            }
            System.out.println(sb.toString());
            vCurr = vCurr.next;
        }
    }

    @SuppressWarnings("unchecked")
    public void bfs(T mulai) {
        Vertex<T> start = findVertex(mulai);
        if (start == null) {
            System.out.println("Vertex awal '" + mulai + "' tidak ditemukan.");
            return;
        }

        T[] visited = (T[]) new Object[vertexCount];
        int visitedCount = 0;

        T[] queue = (T[]) new Object[vertexCount];
        int front = 0;
        int rear = 0;

        visited[visitedCount++] = mulai;
        queue[rear++] = mulai;

        StringBuilder hasil = new StringBuilder("BFS (" + mulai + "): ");
        while (front < rear) {
            T sekarang = queue[front++];
            hasil.append(sekarang);
            if (front < rear || hasUnvisitedNeighbor(sekarang, visited, visitedCount)) {
                // penanda spasi/panah diatur setelah loop
            }
            hasil.append(" ");

            Vertex<T> vSejarah = findVertex(sekarang);
            if (vSejarah != null) {
                GraphEdge<T> eCurr = vSejarah.headEdge;
                while (eCurr != null) {
                    if (!contains(visited, visitedCount, eCurr.tujuan)) {
                        visited[visitedCount++] = eCurr.tujuan;
                        queue[rear++] = eCurr.tujuan;
                    }
                    eCurr = eCurr.next;
                }
            }
        }
        System.out.println(hasil.toString().trim().replace(" ", " -> "));
    }

    private boolean hasUnvisitedNeighbor(T node, T[] visited, int visitedCount) {
        Vertex<T> v = findVertex(node);
        if (v == null) return false;
        GraphEdge<T> e = v.headEdge;
        while (e != null) {
            if (!contains(visited, visitedCount, e.tujuan)) {
                return true;
            }
            e = e.next;
        }
        return false;
    }

    private Vertex<T> findVertex(T data) {
        Vertex<T> curr = headVertex;
        while (curr != null) {
            if (curr.data.equals(data)) {
                return curr;
            }
            curr = curr.next;
        }
        return null;
    }

    private boolean contains(T[] arr, int count, T target) {
        for (int i = 0; i < count; i++) {
            if (arr[i].equals(target)) {
                return true;
            }
        }
        return false;
    }
}