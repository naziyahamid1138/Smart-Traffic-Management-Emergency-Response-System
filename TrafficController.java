import java.util.ArrayList;
import java.util.HashMap;
import java.util.PriorityQueue;

public class TrafficController {

    private ArrayList<Account> accounts;
    private ArrayList<Vehicle> vehicles;
    private ArrayList<EmergencyRequest> emergencyRequests;
    private ArrayList<Junction> junctions;

    private HashMap<String, Location> locations;

    private PriorityQueue<EmergencyVehicle> emergencyVehicles;

    private RoadMap roadMap;

    public TrafficController() {

        accounts = new ArrayList<>();
        vehicles = new ArrayList<>();
        emergencyRequests = new ArrayList<>();
        junctions = new ArrayList<>();

        locations = new HashMap<>();

        emergencyVehicles =
                new PriorityQueue<>(
                        (a, b) ->
                                Integer.compare(
                                        b.getPriority(),
                                        a.getPriority()
                                )
                );

        roadMap = new RoadMap();
    }

    public void addAccount(Account account) {
        accounts.add(account);
    }

    public void addVehicle(Vehicle vehicle) {

        vehicles.add(vehicle);

        if (vehicle instanceof EmergencyVehicle) {

            emergencyVehicles.add(
                    (EmergencyVehicle) vehicle
            );
        }
    }

    public void addLocation(Location location) {

        locations.put(
                location.getLocation(),
                location
        );
    }

    public void addJunction(Junction junction) {

        junctions.add(junction);
    }

    public void addEmergencyRequest(
            EmergencyRequest request) {

        emergencyRequests.add(request);
    }

    public void approveEmergency(
            String requestId)
            throws EmergencyRequestException {

        for (EmergencyRequest request :
                emergencyRequests) {

            if (request.getRequestId()
                    .equals(requestId)) {

                request.approve();
                return;
            }
        }

        throw new EmergencyRequestException(
                "Emergency request not found."
        );
    }

    public void completeEmergency(
            String requestId)
            throws EmergencyRequestException {

        for (EmergencyRequest request :
                emergencyRequests) {

            if (request.getRequestId()
                    .equals(requestId)) {

                request.complete();
                return;
            }
        }

        throw new EmergencyRequestException(
                "Emergency request not found."
        );
    }

    public EmergencyVehicle getNextEmergencyVehicle() {

        return emergencyVehicles.peek();
    }

    public void removeEmergencyVehicle() {

        emergencyVehicles.poll();
    }

    public Location findLocation(String name) {

        return locations.get(name);
    }

    public void addRoute(String from, String to) {

        roadMap.addRoute(from, to);
    }

    public String findEfficientRoute(String from)
            throws InvalidRouteException {

        String route = roadMap.findRoute(from);

        if (route == null) {

            throw new InvalidRouteException(
                    "No route available from " + from
            );
        }

        return route;
    }

    public ArrayList<Account> getAccounts() {
        return accounts;
    }

    public ArrayList<Vehicle> getVehicles() {
        return vehicles;
    }

    public ArrayList<EmergencyRequest>
    getEmergencyRequests() {

        return emergencyRequests;
    }

    public void displayAllAccounts() {

        for (Account account : accounts) {

            System.out.println(account);
            System.out.println("----------------");
        }
    }

    public void displayPriorityList() {

        System.out.println(
                "===== EMERGENCY PRIORITY LIST ====="
        );

        PriorityQueue<EmergencyVehicle> copy =
                new PriorityQueue<>(emergencyVehicles);

        while (!copy.isEmpty()) {

            EmergencyVehicle vehicle = copy.poll();

            System.out.println(
                    vehicle.getVehicleNumber()
                            + " | Priority: "
                            + vehicle.getPriority()
            );
        }
    }

    @Override
    public String toString() {

        return "Traffic Controller\n" +
                "Accounts: " + accounts.size() +
                "\nVehicles: " + vehicles.size() +
                "\nEmergency Requests: "
                + emergencyRequests.size() +
                "\nJunctions: " + junctions.size();
    }

}