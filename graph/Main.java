package graph;

import java.util.ArrayList;
import java.util.Scanner;

// Make sure your BFS class is named GraphBFS


public class Main {

    static Scanner scanner = new Scanner(System.in);
    static ArrayList<Integer> grades = new ArrayList<>();

    public static void main(String[] args) {

        System.out.println("Hello");

        // Score input
        System.out.println("Enter your score:");
        int score = scanner.nextInt();
        scanner.nextLine();

        // String comparison
        String name1 = new String("Dilshan");
        String name2 = "Dilshan";

        System.out.println(name1 == name2);       // false
        System.out.println(name1.equals(name2));  // true

        // String operations
        String str = "Hello World";
        System.out.println(str.length());
        System.out.println(str.isEmpty());
        System.out.println(str.charAt(8));
        System.out.println(str.indexOf("o"));
        System.out.println(str.lastIndexOf("o"));

        System.out.println(str.equalsIgnoreCase("hella world"));
        System.out.println(str.equals("hella world"));

        System.out.println(str.toLowerCase().contains("hello"));
        System.out.println(str.startsWith("H"));
        System.out.println(str.endsWith("d"));

        // Vowel count
        System.out.println("Enter a string:");
        String input = scanner.nextLine();
        int vowelCount = findVowels(input);
        System.out.println("Vowel count = " + vowelCount);

        // Arrays
        int[] numArray = {1, 2, 3, 4, 5};
        for (int n : numArray) System.out.println(n);

        // ArrayList
        ArrayList<String> fruits = new ArrayList<>();
        fruits.add("Apple");
        fruits.add("Banana");
        fruits.add("Orange");
        fruits.add(1, "Cherry");
        fruits.set(1, "Blackberry");

        System.out.println(fruits);
        System.out.println(fruits.get(2));

        // MENU
        int choice;
        do {
            displayMenu();
            choice = scanner.nextInt();

            switch (choice) {
                case 1 -> addGrade();
                case 2 -> removeGrade();
                case 3 -> displayGrades();
                case 4 -> showStatistics();
                case 5 -> searchGrade();
                case 6 -> System.out.println("Exiting...");
                case 7 -> displayGraph();
                default -> System.out.println("Invalid choice!");
            }

        } while (choice != 6);

        scanner.close();
    }

    // ===============================
    // MENU METHODS
    // ===============================

    public static void displayMenu() {
        System.out.println("\n===== Student Grade Calculator =====");
        System.out.println("1. Add Grade");
        System.out.println("2. Remove Grade");
        System.out.println("3. Display Grades");
        System.out.println("4. Show Statistics");
        System.out.println("5. Search Grade");
        System.out.println("6. Exit");
        System.out.println("7. Display Graphs");
        System.out.print("Enter your choice: ");
    }

    public static void addGrade() {
        System.out.print("Enter grade: ");
        int grade = scanner.nextInt();
        grades.add(grade);
        System.out.println("Added.");
    }

    public static void removeGrade() {
        System.out.print("Enter grade to remove: ");
        int grade = scanner.nextInt();
        if (grades.remove(Integer.valueOf(grade))) System.out.println("Removed.");
        else System.out.println("Not found.");
    }

    public static void displayGrades() {
        if (grades.isEmpty()) System.out.println("No grades.");
        else System.out.println("Grades: " + grades);
    }

    public static void showStatistics() {
        if (grades.isEmpty()) {
            System.out.println("No grades.");
            return;
        }
        int total = 0;
        int highest = grades.get(0);
        int lowest = grades.get(0);

        for (int g : grades) {
            total += g;
            if (g > highest) highest = g;
            if (g < lowest) lowest = g;
        }

        double avg = (double) total / grades.size();
        System.out.println("Total: " + total);
        System.out.println("Average: " + avg);
        System.out.println("Highest: " + highest);
        System.out.println("Lowest: " + lowest);
    }

    public static void searchGrade() {
        System.out.print("Enter grade: ");
        int grade = scanner.nextInt();
        if (grades.contains(grade)) System.out.println("Found.");
        else System.out.println("Not found.");
    }

    // ===============================
    // GRAPH METHOD
    // ===============================

    public static void displayGraph() {

        System.out.println("\n--- Adjacency Matrix Graph ---");

        adjacencyMatrixGraph graph = new adjacencyMatrixGraph(4, false);

        graph.addEdge(0, 1);
        graph.addEdge(0, 2);
        graph.addEdge(1, 2);
        graph.addWeightEdge(2, 3, 4);
        graph.displayMatrix();
        graph.getNeighbour(0);
        System.out.println("BFS Traversal:");
        graph.bfs(0);

        System.out.println("\n--- Adjacency List Weighted Graph ---");
        adjacencyListWeightedGraph graph1 = new adjacencyListWeightedGraph(5, false);

        graph1.addWeightedEdge(0, 1, 10);
        graph1.addWeightedEdge(0, 2, 5);
        graph1.addWeightedEdge(1, 3, 2);
        graph1.getNeighbour(0);
        System.out.println("Degree of 0: " + graph1.getDegree(0));

        System.out.println("\n--- Adjacency List Graph ---");

        adjacencyListGraph graph2 = new adjacencyListGraph(5, false);

        graph2.addEdge(0, 1);
        graph2.addEdge(0, 4);
        graph2.addEdge(1, 2);
        graph2.addEdge(1, 3);
        graph2.addEdge(1, 4);
        graph2.addEdge(2, 3);
        graph2.addEdge(3, 4);

        System.out.println("Has edge (1,2)? " + graph2.hasEdge(1, 2));
        System.out.println("Neighbors of vertex 1: " + graph2.getNeighbors(1));
        System.out.println("Degree of vertex 1: " + graph2.getDegree(1));
        graph2.removeEdge(1, 2);
        System.out.println("Has edge (1,2) after removal? " + graph2.hasEdge(1, 2));
        System.out.println("New neighbors of vertex 1: " + graph2.getNeighbors(1));

        System.out.println("\n--- BFS Graph ---");

        graphBFS graph3 = new graphBFS(6);

        graph3.addEdge(0, 1);
        graph3.addEdge(0, 2);
        graph3.addEdge(1, 3);
        graph3.addEdge(1, 4);
        graph3.addEdge(2, 5);
        graph3.bfs(0);
    }

    // ===============================
    // HELPER METHOD
    // ===============================

    public static int findVowels(String text) {
        int count = 0;
        text = text.toLowerCase();
        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);
            if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') count++;
        }
        return count;
    }
}