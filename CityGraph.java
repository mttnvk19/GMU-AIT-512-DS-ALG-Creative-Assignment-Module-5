/**
 * AIT 512 Module 5 Creative Assignment
 * City Graph class
 * @author Matthew Novak
 */
package m5b.d1ca;

import java.util.*;

/**
 * Represents a city street network as an undirected graph
 * Each intersection is a node, and streets are edges
 */
public class CityGraph {
	
	private Map<String, List<String>> adjacencyList;
    private Map<String, String> intersectionNames;
    
    public CityGraph() {
        adjacencyList = new HashMap<>();
        intersectionNames = new HashMap<>();
    }
    
    /**
     * Adds an intersection (node) to the city network
     * @param id Unique identifier for the intersection
     * @param name Descriptive name of the location
     */
    public void addIntersection(String id, String name) {
        adjacencyList.putIfAbsent(id, new ArrayList<>());
        intersectionNames.put(id, name);
    }
    
    /**
     * Adds a bidirectional street connection between two intersections
     * This creates an undirected edge in the graph
     * @param intersection1 First intersection ID
     * @param intersection2 Second intersection ID
     */
    public void addStreet(String intersection1, String intersection2) {
        // Add edge in both directions (undirected graph)
        adjacencyList.get(intersection1).add(intersection2);
        adjacencyList.get(intersection2).add(intersection1);
    }
    
    /**
     * Gets all neighbors of a given intersection
     * @param intersection The intersection ID
     * @return List of connected intersection IDs
     */
    public List<String> getNeighbors(String intersection) {
        return adjacencyList.getOrDefault(intersection, new ArrayList<>());
    }
    
    /**
     * Gets the descriptive name of an intersection
     * @param id The intersection ID
     * @return The intersection name
     */
    public String getIntersectionName(String id) {
        return intersectionNames.getOrDefault(id, id);
    }
    
    /**
     * Gets all intersections in the city network
     * @return Set of all intersection IDs
     */
    public Set<String> getAllIntersections() {
        return adjacencyList.keySet();
    }
    
    /**
     * Prints the entire city network structure
     */
    public void printNetwork() {
        System.out.println("\n=== CITY STREET NETWORK ===");
        for (String intersection : adjacencyList.keySet()) {
            System.out.print(intersection + " (" + getIntersectionName(intersection) + ") -> ");
            List<String> neighbors = adjacencyList.get(intersection);
            for (int i = 0; i < neighbors.size(); i++) {
                System.out.print(neighbors.get(i));
                if (i < neighbors.size() - 1) {
                    System.out.print(", ");
                }
            }
            System.out.println();
        }
        System.out.println("===========================\n");
    }

}
