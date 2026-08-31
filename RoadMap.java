import java.util.HashMap;

public class RoadMap {

    private HashMap<String, String> routes;

    public RoadMap() {
        routes = new HashMap<>();
    }

    public RoadMap(String firstLocation,
                   String firstDestination) {

        routes = new HashMap<>();

        addRoute(firstLocation, firstDestination);
    }

    public void addRoute(String from, String to) {

        routes.put(from, to);
    }

    public String findRoute(String from) {

        if (routes.containsKey(from)) {
            return routes.get(from);
        }

        return null;
    }

    public void removeRoute(String from) {
        routes.remove(from);
    }

    public void displayRoutes() {

        for (String from : routes.keySet()) {

            System.out.println(
                    from + " -> " + routes.get(from)
            );
        }
    }

    @Override
    public String toString() {
        return "Road Map Routes: " + routes;
    }
}