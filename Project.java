import javax.swing.SwingUtilities;

public class Project {

    public static void main(String[] args) {

        TrafficController controller =
                new TrafficController();

        // =========================
        // Create Passenger
        // =========================

        Passenger passenger =
                new Passenger(
                        "P001",
                        "Rahim",
                        "01711111111",
                        "GEC",
                        "2 No Gate"
                );

        controller.addAccount(passenger);

        // =========================
        // Create Normal Vehicle
        // =========================

        Vehicle vehicle =
                new Vehicle(
                        "V001",
                        "Karim",
                        "01722222222",
                        "CTG-1234",
                        "Car",
                        "GEC",
                        "Oxygen"
                );

        controller.addVehicle(vehicle);

        // =========================
        // Create Emergency Vehicle
        // =========================

        EmergencyVehicle ambulance =
                new EmergencyVehicle(
                        "EV001",
                        "Hospital",
                        "01733333333",
                        "AMB-101",
                        "Ambulance",
                        "GEC",
                        "Hospital",
                        "Medical",
                        5
                );

        controller.addVehicle(ambulance);

        // =========================
        // Create Police
        // =========================

        Police police =
                new Police(
                        "PO001",
                        "Officer Rahman",
                        "01744444444",
                        "POL-101",
                        "GEC Junction",
                        true
                );

        controller.addAccount(police);

        // =========================
        // Location
        // =========================

        Location location =
                new Location(
                        "L001",
                        "GEC",
                        80
                );

        controller.addLocation(location);

        // =========================
        // Road Map
        // =========================

        controller.addRoute(
                "GEC",
                "Hospital"
        );

        // =========================
        // Dynamic Binding
        // =========================

        Account[] accounts = {
                passenger,
                vehicle,
                ambulance,
                police
        };

        System.out.println(
                "===== DYNAMIC BINDING ====="
        );

        for (Account account : accounts) {

            System.out.println(
                    account.describe()
            );
        }

        // =========================
        // Priority List
        // =========================

        controller.displayPriorityList();

        // =========================
        // Display Location
        // =========================

        System.out.println(
                "\n===== LOCATION ====="
        );

        System.out.println(location);



        SwingUtilities.invokeLater(() -> {

            TrafficSystemGUI gui =
                    new TrafficSystemGUI();

            gui.setVisible(true);
        });
    }
}