public class EmergencyVehicle extends Vehicle {

    private String emergencyType;
    private int priority;

    public EmergencyVehicle() {
        this("EV000", "Emergency", "0000000000",
                "UNKNOWN", "Ambulance",
                "Unknown", "Unknown",
                "Medical", 5);
    }

    public EmergencyVehicle(String id, String name, String phone,
                            String vehicleNumber, String vehicleType,
                            String currentLocation, String destination,
                            String emergencyType, int priority) {

        super(id, name, phone, vehicleNumber, vehicleType,
                currentLocation, destination);

        this.emergencyType = emergencyType;
        this.priority = priority;
    }

    public String getEmergencyType() {
        return emergencyType;
    }

    public void setEmergencyType(String emergencyType) {
        this.emergencyType = emergencyType;
    }

    public int getPriority() {
        return priority;
    }

    public void setPriority(int priority) {
        this.priority = priority;
    }

    public void activateEmergency() {
        System.out.println(
                "Emergency activated for " + getVehicleNumber()
        );
    }

    @Override
    public String describe() {

        String parentDescription = super.describe();

        return parentDescription +
                " | Emergency: " + emergencyType +
                " | Priority: " + priority;
    }

    @Override
    public String toString() {
        return super.toString() +
                "\nEmergency Type: " + emergencyType +
                "\nPriority: " + priority;
    }
}