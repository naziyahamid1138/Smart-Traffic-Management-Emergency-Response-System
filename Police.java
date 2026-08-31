public class Police extends Account {

    private String policeId;
    private String assignedLocation;
    private boolean onDuty;

    public Police() {
        this("PO000", "Unknown", "0000000000",
                "POL000", "Unknown", false);
    }

    public Police(String id, String name, String phone,
                  String policeId, String assignedLocation,
                  boolean onDuty) {

        super(id, name, phone);

        this.policeId = policeId;
        this.assignedLocation = assignedLocation;
        this.onDuty = onDuty;
    }

    public String getPoliceId() {
        return policeId;
    }

    public void setPoliceId(String policeId) {
        this.policeId = policeId;
    }

    public String getAssignedLocation() {
        return assignedLocation;
    }

    public void setAssignedLocation(String assignedLocation) {
        this.assignedLocation = assignedLocation;
    }

    public boolean isOnDuty() {
        return onDuty;
    }

    public void setOnDuty(boolean onDuty) {
        this.onDuty = onDuty;
    }

    public void approveEmergency() {
        System.out.println("Emergency approved by police.");
    }

    public void clearJunction() {
        System.out.println(
                "Junction cleared by police at " +
                        assignedLocation
        );
    }

    @Override
    public String describe() {
        return "Police: " + getName() +
                " | Assigned: " + assignedLocation +
                " | On Duty: " + onDuty;
    }

    @Override
    public String toString() {
        return super.toString() +
                "\nPolice ID: " + policeId +
                "\nAssigned Location: " + assignedLocation +
                "\nOn Duty: " + onDuty;
    }
}