package graph;

import graph.Edge;

import java.util.ArrayList;
import java.util.List;

public class adjacencyListWeightedGraph {
    int vertices;
    boolean isDirected;
    List<List<Edge>> adjacencyList;

    public adjacencyListWeightedGraph(int vertices, boolean isDirected) {
        this.vertices = vertices;
        this.isDirected = isDirected;
        this.adjacencyList = new ArrayList<>(vertices);
        for(int i= 0; i< vertices ; i++) {
            adjacencyList.add(new ArrayList<Edge>());
        }

    }

    public void addEdge(int source, int destination){
        addWeightedEdge(source, destination, 1);
    }

    public void addWeightedEdge(int source, int destination, int weight) {
        adjacencyList.get(source).add(new Edge(destination,weight));
        if(!isDirected) {
            adjacencyList.get(destination).add(new Edge(source,weight));
        }
    }

    public void removeEdge(int source, int destination) {
        adjacencyList.get(source).removeIf(edge -> edge.destination == destination);
//        List<Edge> edges = adjacencyList.get(source);
//        Edge deleteEdge = null;
//        for (Edge edge : edges) {
//            if (edge.destination == destination) {
//                deleteEdge = edge;
//            }
//        }
//
//        if(deleteEdge != null){
//            adjacencyList.get(source).remove(deleteEdge);
//        }
    }

    //Get neighbors
    public void getNeighbour(int vertex){
        List<Edge> neighbors = adjacencyList.get(vertex);

        System.out.print("Neighbors of " + vertex + ": ");
        for (Edge edge : neighbors) {
            System.out.print(edge.destination + " ");
        }
        System.out.println();
    }

    //Get degree
    public int getDegree(int vertices){
        return adjacencyList.get(vertices).size();
    }


    public boolean hasEdge(int source, int destination) {
        List<Edge> edges = adjacencyList.get(source);

        for (Edge edge : edges) {
            if (edge.destination == destination) {
                return true;
            }
        }
        return false;
    }






}

