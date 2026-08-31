public class Passenger extends Account {
    private String currentLocation;
    private String destination;

    public Passenger() {
        this("P000", "Unknown", "0000000000",
                "Unknown", "Unknown");
    }

    public Passenger(String id, String name, String phone, String currentLocation, String destination) {

        super(id, name, phone);

        this.currentLocation = currentLocation;
        this.destination = destination;
    }

    public String getCurrentLocation() {
        return currentLocation;
    }

    public void setCurrentLocation(String currentLocation) {
        this.currentLocation = currentLocation;
    }

    public String getDestination() {
        return destination;
    }

    public void setDestination(String destination) {
        this.destination = destination;
    }

    public void requestRoadCrossing() {
        System.out.println(
                "Road crossing requested by " + getName());
    }

    @Override
    public String describe() {
        return "Passenger: " + getName() +
                " | From: " + currentLocation +
                " | To: " + destination;
    }

    @Override
    public String toString() {
        return super.toString() +
                "\nCurrent Location: " + currentLocation +
                "\nDestination: " + destination;
    }
}
