package graph;

import java.util.LinkedList;
import java.util.Queue;

public class adjacencyMatrixGraph {

    int[][] matrix;
    int vertices;
    boolean isDirected;

    public adjacencyMatrixGraph(int vertices, boolean isDirected) {
        this.vertices = vertices;
        this.isDirected = isDirected;
        this.matrix = new int[vertices][vertices];
        System.out.println("Created " + (isDirected ? "directed" : "undirected") + " graph with " + vertices + " vertices");
    }

    // Add edge
    public void addEdge(int source, int destination) {
        matrix[source][destination] = 1;
        if (!isDirected) {
            matrix[destination][source] = 1;
        }
    }

    // Add weighted edge
    public void addWeightEdge(int source, int destination, int weight) {
        matrix[source][destination] = weight;
        if (!isDirected) {
            matrix[destination][source] = weight;
        }
    }

    public boolean hasEdge(int source, int destination) {
        return matrix[source][destination] != 0;
    }

    public void getNeighbour(int vertex) {
        System.out.print("Neighbors of " + vertex + ": ");
        for (int i = 0; i < vertices; i++) {
            if (matrix[vertex][i] != 0) {
                System.out.print(i + " ");
            }
        }
        System.out.println();
    }

    public void removeEdge(int source, int destination) {
        matrix[source][destination] = 0;
        if (!isDirected) {
            matrix[destination][source] = 0;
        }
    }

    public void displayMatrix() {
        System.out.println("Adjacency Matrix:");
        for (int i = 0; i < vertices; i++) {
            for (int j = 0; j < vertices; j++) {
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println();
        }
    }

    // BFS Traversal
    public void bfs(int startVertex) {
        boolean[] visited = new boolean[vertices];
        Queue<Integer> queue = new LinkedList<>();

        visited[startVertex] = true;
        queue.add(startVertex);

        System.out.print("BFS Traversal: ");

        while (!queue.isEmpty()) {
            int current = queue.poll();
            System.out.print(current + " ");

            for (int i = 0; i < vertices; i++) {
                if (matrix[current][i] != 0 && !visited[i]) {
                    visited[i] = true;
                    queue.add(i);
                }
            }
        }
        System.out.println();
    }
}