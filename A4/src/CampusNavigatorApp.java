import java.io.Serializable;
import java.util.*;

public class CampusNavigatorApp implements Serializable {
    static final long serialVersionUID = 99L;
    static final double INF = Double.POSITIVE_INFINITY;

    public HashMap<Station, Station> predecessors = new HashMap<>();
    public HashMap<Set<Station>, Double> times = new HashMap<>();

    public CampusNavigatorNetwork readCampusNavigatorNetwork(String filename) {
        CampusNavigatorNetwork network = new CampusNavigatorNetwork();
        network.readInput(filename);
        return network;
    }

    /**
     * Calculates the fastest route from the user's selected starting point to 
     * the desired destination, using the campus golf cart network and walking paths.
     * @return List of RouteDirection instances
     */
    public List<RouteDirection> getFastestRouteDirections(CampusNavigatorNetwork network) {
        List<RouteDirection> routeDirections = new ArrayList<>();

        if (network == null || network.startPoint == null || network.destinationPoint == null || network.lines == null) {
            return routeDirections;
        }

        List<Station> allStations = new ArrayList<>();
        allStations.add(network.startPoint);
        allStations.add(network.destinationPoint);

        for (CartLine line : network.lines) {
            if (line.cartLineStations != null) {
                allStations.addAll(line.cartLineStations);
            }
        }


        Map<Station, Double> minTime = new HashMap<>();
        Map<Station, Station> previous = new HashMap<>();
        Map<Station, Boolean> isCartRide = new HashMap<>();

        for (Station station : allStations) {
            minTime.put(station, INF);
        }
        minTime.put(network.startPoint, 0.0);

        PriorityQueue<Station> queue = new PriorityQueue<>(
                Comparator.comparing(station -> minTime.getOrDefault(station, INF))
        );
        queue.add(network.startPoint);

        while (!queue.isEmpty()) {
            Station current = queue.poll();

            if (current.equals(network.destinationPoint)) {
                break;
            }

            for (Station neighbor : allStations) {
                if (current.equals(neighbor)) continue;

                double distance = calculateDistance(current.coordinates, neighbor.coordinates);
                double walkTime = distance / network.averageWalkingSpeed;

                if (minTime.get(current) + walkTime < minTime.getOrDefault(neighbor, INF)) {
                    minTime.put(neighbor, minTime.get(current) + walkTime);
                    previous.put(neighbor, current);
                    isCartRide.put(neighbor, false);

                    queue.remove(neighbor);
                    queue.add(neighbor);
                }
            }

            for (CartLine line : network.lines) {
                List<Station> stations = line.cartLineStations;

                int currentIndex = -1;
                for (int i = 0; i < stations.size(); i++) {
                    if (isSame(stations.get(i), current)) {
                        currentIndex = i;
                        break;
                    }
                }

                if (currentIndex != -1) {
                    if (currentIndex > 0) {
                        Station prev = stations.get(currentIndex - 1);
                        double distance = calculateDistance(current.coordinates, prev.coordinates);
                        double cartTime = distance / network.averageCartSpeed;

                        if (minTime.get(current) + cartTime < minTime.getOrDefault(prev, INF)) {
                            minTime.put(prev, minTime.get(current) + cartTime);
                            previous.put(prev, current);
                            isCartRide.put(prev, true);
                            queue.remove(prev);
                            queue.add(prev);
                        }
                    }

                    if (currentIndex < stations.size() - 1) {
                        Station next = stations.get(currentIndex + 1);
                        double distance = calculateDistance(current.coordinates, next.coordinates);
                        double cartTime = distance / network.averageCartSpeed;

                        if (minTime.get(current) + cartTime < minTime.getOrDefault(next, INF)) {
                            minTime.put(next, minTime.get(current) + cartTime);
                            previous.put(next, current);
                            isCartRide.put(next, true);
                            queue.remove(next);
                            queue.add(next);
                        }
                    }
                }
            }
        }

        List<Station> path = new ArrayList<>();
        Station current = network.destinationPoint;

        while (current != null) {
            path.add(current);
            current = previous.get(current);
        }

        Collections.reverse(path);

        for (int i = 1; i < path.size(); i++) {
            Station from = path.get(i-1);
            Station to = path.get(i);
            boolean isCar = isCartRide.getOrDefault(to, false);

            double distance = calculateDistance(from.coordinates, to.coordinates);
            double time;

            if (isCar) {
                time = distance / network.averageCartSpeed;
            } else {
                time = distance / network.averageWalkingSpeed;
            }

            RouteDirection direction = new RouteDirection(
                    from.description,
                    to.description,
                    time,
                    isCar
            );

            routeDirections.add(direction);
        }

        return routeDirections;
    }

    //HELPER function
    private boolean isSame(Station s1, Station s2) {
        if (s1 == null || s2 == null || s1.coordinates == null || s2.coordinates == null) {
            return false;
        }
        return s1.coordinates.x == s2.coordinates.x && s1.coordinates.y == s2.coordinates.y;
    }

    private double calculateDistance(Point p1, Point p2) {
        return Math.sqrt(Math.pow(p2.x - p1.x, 2) + Math.pow(p2.y - p1.y, 2));
    }

    /**
     * Function to print the route directions to STDOUT
     */
    public void printRouteDirections(List<RouteDirection> directions) {
        
        // TODO: Your code goes here
        if (directions == null || directions.isEmpty()) {
            return;
        }

        double total = 0;
        for (RouteDirection dir : directions) {
            total += dir.duration;
        }

        int min = (int) Math.round(total);
        System.out.println("The fastest route takes " + min + " minute(s).");
        System.out.println("Directions");
        System.out.println("----------");

        for (int i = 0; i < directions.size(); i++) {
            RouteDirection dir = directions.get(i);
            String action = dir.cartRide ? "Ride the cart" : "Walk";

            System.out.printf("%d. %s from \"%s\" to \"%s\" for %.2f minutes.\n",
                    i + 1, action, dir.startStationName, dir.endStationName, dir.duration);
        }
    }
}
