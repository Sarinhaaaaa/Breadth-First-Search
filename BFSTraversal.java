import java.util.*;
import java.util.Scanner;

public class BFSTraversal {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter number of vertices: ");
        int size = scanner.nextInt();
        DirectedGraph<Character> network = new DirectedGraph<>(size);

        for(int i = 0; i < size; i++){
            System.out.println("Enter label for vertex " + i + ": " );
            char label = scanner.next().charAt(0);
            network.addVertex(label);
        }

        System.out.println("Enter number of edges: ");
        int edgeCount = scanner.nextInt();

    for (int i = 0; i < edgeCount; i++){
        System.out.println("Enter edge (from to) as indexes, ex: (0 1)");
        int from = scanner.nextInt();
        int to = scanner.nextInt();
        network.connect(from, to);

    }  
     
        network.displayMatrix();
        
        System.out.print("\nEnter starting vertex index for BFS: ");
        int startIndex = scanner.nextInt();

        System.out.println("\nBreadth-First starting from " + network.getVertex(startIndex) + ": ");
        network.breadthFirst(startIndex);

        scanner.close();
    }
}

class DirectedGraph<T> {
    private final List<T> vertices;
    private final boolean[][] edges;

    public DirectedGraph(int size) {
        vertices = new ArrayList<>();
        edges = new boolean[size][size];
    }

    public void addVertex(T value) {
        vertices.add(value);
    }

    public T getVertex(int index){
        return vertices.get(index);
    }

    public void connect(int from, int to) {
        edges[from][to] = true;
    }

    public boolean hasConnection(int from, int to) {
        return edges[from][to];
    }

    public void displayMatrix() {
        System.out.print("  ");
        for (T v : vertices) {
            System.out.print(v + " ");
        }
        System.out.println();

        for (int i = 0; i < edges.length; i++) {
            System.out.print(vertices.get(i) + " ");
            for (boolean link : edges[i]) {
                System.out.print((link ? 1 : 0) + " ");
            }
            System.out.println();
        }
    }

    public void breadthFirst(int startIndex) {
        Queue<Integer> queue = new LinkedList<>();
        boolean[] visited = new boolean[vertices.size()];

        queue.add(startIndex);
        visited[startIndex] = true;

        while (!queue.isEmpty()) {
            int current = queue.poll();
            System.out.println("Visited " + vertices.get(current));

            for (int neighbor = 0; neighbor < edges[current].length; neighbor++) {
                if (edges[current][neighbor] && !visited[neighbor]) {
                    queue.offer(neighbor);
                    visited[neighbor] = true;
                }
            }
        }
    }
}