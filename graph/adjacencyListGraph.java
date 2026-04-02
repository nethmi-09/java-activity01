package graph;

import java.util.ArrayList;
import java.util.List;

public class adjacencyListGraph {
    int vertices;
    boolean isDirected;
    List<List<Integer>> adjacencyList;

    public adjacencyListGraph(int vertices, boolean isDirected){
        this.vertices = vertices;
        this.isDirected = isDirected;
        this.adjacencyList = new ArrayList<>(vertices);

        for (int i=0; i< vertices; i++) {
            adjacencyList.add(new ArrayList<Integer>());
        }
    }

    public void addEdge(int source, int destination){
        adjacencyList.get(source).add(destination);
        if(!isDirected) {
            adjacencyList.get(destination).add(source);
        }
    }

    // 1. removeEdge()
    public void removeEdge(int source, int destination) {
        // Use Integer.valueOf to ensure we remove by object value, not index
        adjacencyList.get(source).remove(Integer.valueOf(destination));
        if (!isDirected) {
            adjacencyList.get(destination).remove(Integer.valueOf(source));
        }
    }

    // 2. hasEdge()
    public boolean hasEdge(int source, int destination) {
        return adjacencyList.get(source).contains(destination);
    }

    // 3. getNeighbors()
    public List<Integer> getNeighbors(int vertex) {
        return new ArrayList<>(adjacencyList.get(vertex));
    }

    // 4. getDegree()
    public int getDegree(int vertex) {
        return adjacencyList.get(vertex).size();
}
