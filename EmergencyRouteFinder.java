/**
 * AIT 512 Module 5 Creative Assignment
 * Emergency Route Finder Class
 * Breadth First Search (BFS) algorithm
 * @author Matthew Novak
 */
package m5b.d1ca;

import java.util.*;

/**
 * Uses BFS to find the shortest path for emergency vehicles
 * BFS guarantees the shortest path in an unweighted graph
 */
public class EmergencyRouteFinder {
private CityGraph cityGraph;
    
    public EmergencyRouteFinder(CityGraph graph) {
        this.cityGraph = graph;
    }
    
    /**
     * Finds the shortest route using Breadth-First Search (BFS)
     * @param start Starting intersection (emergency vehicle location)
     * @param destination Target intersection (incident location)
     * @return List of intersections forming the shortest path
     */
    public List<String> findShortestRoute(String start, String destination) {
        // Queue for BFS traversal - FIFO structure
        Queue<String> queue = new LinkedList<>();
        
        // Track visited intersections to avoid cycles
        Set<String> visited = new HashSet<>();
        
        // Map to reconstruct the path: child -> parent
        Map<String, String> parentMap = new HashMap<>();
        
        // Initialize BFS
        queue.offer(start);
        visited.add(start);
        parentMap.put(start, null);
        
        System.out.println("Starting BFS from " + start + " to " + destination);
        System.out.println("BFS Traversal Order:");
        
        // BFS main loop
        while (!queue.isEmpty()) {
            String current = queue.poll();
            System.out.println("  Visiting: " + current + " (" + 
                             cityGraph.getIntersectionName(current) + ")");
            
            // Check if we reached the destination
            if (current.equals(destination)) {
                System.out.println("  >> DESTINATION FOUND!\n");
                return reconstructPath(parentMap, start, destination);
            }
            
            // Explore all neighboring intersections
            for (String neighbor : cityGraph.getNeighbors(current)) {
                if (!visited.contains(neighbor)) {
                    visited.add(neighbor);
                    parentMap.put(neighbor, current);
                    queue.offer(neighbor);
                    System.out.println("    Added to queue: " + neighbor);
                }
            }
        }
        
        // No path found
        System.out.println("  >> NO PATH FOUND\n");
        return new ArrayList<>();
    }
    
    /**
     * Reconstructs the path from start to destination using parent map
     * @param parentMap Map of child to parent intersections
     * @param start Starting intersection
     * @param destination Target intersection
     * @return List representing the path
     */
    private List<String> reconstructPath(Map<String, String> parentMap, 
                                        String start, String destination) {
        List<String> path = new ArrayList<>();
        String current = destination;
        
        // Trace back from destination to start
        while (current != null) {
            path.add(current);
            current = parentMap.get(current);
        }
        
        // Reverse to get path from start to destination
        Collections.reverse(path);
        return path;
    }
    
    /**
     * Prints the route in a user-friendly format
     * @param route List of intersection IDs in the path
     */
    public void printRoute(List<String> route) {
        if (route.isEmpty()) {
            System.out.println("No route available.");
            return;
        }
        
        System.out.println("=== EMERGENCY ROUTE ===");
        System.out.println("Total intersections: " + route.size());
        System.out.println("Route distance: " + (route.size() - 1) + " blocks\n");
        
        for (int i = 0; i < route.size(); i++) {
            String intersection = route.get(i);
            String name = cityGraph.getIntersectionName(intersection);
            
            if (i == 0) {
                System.out.println("START: " + intersection + " - " + name);
            } else if (i == route.size() - 1) {
                System.out.println("END:   " + intersection + " - " + name + " [INCIDENT LOCATION]");
            } else {
                System.out.println("  ->   " + intersection + " - " + name);
            }
        }
        System.out.println("======================\n");
    }
    
    /**
     * Calculates estimated time of arrival
     * @param route The path to travel
     * @param avgSpeedKmh Average speed in km/h
     * @param blockLengthKm Average block length in km
     * @return ETA in minutes
     */
    public double calculateETA(List<String> route, double avgSpeedKmh, 
                              double blockLengthKm) {
        if (route.isEmpty()) return 0;
        
        int blocks = route.size() - 1;
        double distanceKm = blocks * blockLengthKm;
        double timeHours = distanceKm / avgSpeedKmh;
        double timeMinutes = timeHours * 60;
        
        return timeMinutes;
    }

}
