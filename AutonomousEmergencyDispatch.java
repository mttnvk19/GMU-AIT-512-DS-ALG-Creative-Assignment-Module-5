/**
 * AIT 512 Module 5 Creative Assignment
 * Testing class for creative assignment
 * @author Matthew Novak
 */
package m5b.d1ca;

import java.util.List;
import java.util.Date;

public class AutonomousEmergencyDispatch {

	public static void main(String[] args) {
		Date date = new Date();
		System.out.println("Module 5 - Creative Assignment Matthew Novak");
		System.out.println("Executed on: "+ date);
		System.out.println();
		
		// Print program header
        printHeader();
        
        // Create the city street network (undirected graph)
        CityGraph cityNetwork = buildCityNetwork();
        
        // Display the network structure
        cityNetwork.printNetwork();
        
        // Create the route finder with BFS algorithm
        EmergencyRouteFinder routeFinder = new EmergencyRouteFinder(cityNetwork);
        
        // Scenario 1: Ambulance dispatch
        System.out.println("\n" + "=".repeat(50));
        System.out.println("SCENARIO 1: Medical Emergency");
        System.out.println("=".repeat(50));
        System.out.println("Emergency Type: Medical - Heart Attack");
        System.out.println("Vehicle: Autonomous Ambulance Unit #7");
        System.out.println("Current Location: Hospital (A)");
        System.out.println("Incident Location: Shopping Mall (G)");
        System.out.println("=".repeat(50) + "\n");
        
        List<String> route1 = routeFinder.findShortestRoute("A", "G");
        routeFinder.printRoute(route1);
        
        double eta1 = routeFinder.calculateETA(route1, 60.0, 0.5);
        System.out.println("Estimated Time of Arrival: " + 
                         String.format("%.2f", eta1) + " minutes");
        System.out.println("Vehicle dispatched with lights and sirens activated.\n");
        
        // Scenario 2: Fire truck dispatch
        System.out.println("\n" + "=".repeat(50));
        System.out.println("SCENARIO 2: Fire Emergency");
        System.out.println("=".repeat(50));
        System.out.println("Emergency Type: Structure Fire");
        System.out.println("Vehicle: Autonomous Fire Truck Unit #3");
        System.out.println("Current Location: Fire Station (D)");
        System.out.println("Incident Location: Residential Area (H)");
        System.out.println("=".repeat(50) + "\n");
        
        List<String> route2 = routeFinder.findShortestRoute("D", "H");
        routeFinder.printRoute(route2);
        
        double eta2 = routeFinder.calculateETA(route2, 55.0, 0.5);
        System.out.println("Estimated Time of Arrival: " + 
                         String.format("%.2f", eta2) + " minutes");
        System.out.println("Vehicle dispatched with full emergency equipment.\n");
        
        // Scenario 3: Police response
        System.out.println("\n" + "=".repeat(50));
        System.out.println("SCENARIO 3: Police Emergency");
        System.out.println("=".repeat(50));
        System.out.println("Emergency Type: Traffic Accident");
        System.out.println("Vehicle: Autonomous Police Unit #12");
        System.out.println("Current Location: Police Station (E)");
        System.out.println("Incident Location: Business District (B)");
        System.out.println("=".repeat(50) + "\n");
        
        List<String> route3 = routeFinder.findShortestRoute("E", "B");
        routeFinder.printRoute(route3);
        
        double eta3 = routeFinder.calculateETA(route3, 65.0, 0.5);
        System.out.println("Estimated Time of Arrival: " + 
                         String.format("%.2f", eta3) + " minutes");
        System.out.println("Vehicle dispatched for traffic management.\n");
        
        
    }
    
    /**
     * Prints the program header with name, author, and date
     */
    private static void printHeader() {
        System.out.println("\n" + "=".repeat(60));
        System.out.println("  AUTONOMOUS EMERGENCY VEHICLE DISPATCH SYSTEM");
        System.out.println("  Optimal Route Finder for Emergency Response");
        System.out.println("=".repeat(60));
        
    }
    
    /**
     * Builds a realistic city street network as an undirected graph
     * Represents a medium-sized city with 10 key intersections
     * @return CityGraph representing the city network
     */
    private static CityGraph buildCityNetwork() {
        CityGraph city = new CityGraph();
        
        // Add intersections (nodes) - representing key locations in the city
        city.addIntersection("A", "Central Hospital");
        city.addIntersection("B", "Business District");
        city.addIntersection("C", "University Campus");
        city.addIntersection("D", "Fire Station");
        city.addIntersection("E", "Police Station");
        city.addIntersection("F", "City Park");
        city.addIntersection("G", "Shopping Mall");
        city.addIntersection("H", "Residential Area");
        city.addIntersection("I", "Industrial Zone");
        city.addIntersection("J", "Airport Access");
        
        // Add streets (undirected edges) - bidirectional roads
        // Network designed for realistic urban connectivity
        city.addStreet("A", "B");  // Hospital to Business District
        city.addStreet("A", "C");  // Hospital to University
        city.addStreet("B", "C");  // Business to University
        city.addStreet("B", "D");  // Business to Fire Station
        city.addStreet("B", "E");  // Business to Police Station
        city.addStreet("C", "F");  // University to Park
        city.addStreet("D", "E");  // Fire Station to Police Station
        city.addStreet("D", "G");  // Fire Station to Mall
        city.addStreet("E", "F");  // Police Station to Park
        city.addStreet("F", "G");  // Park to Mall
        city.addStreet("F", "H");  // Park to Residential
        city.addStreet("G", "H");  // Mall to Residential
        city.addStreet("G", "I");  // Mall to Industrial
        city.addStreet("H", "I");  // Residential to Industrial
        city.addStreet("I", "J");  // Industrial to Airport
        
        return city;
    }
		

	}
