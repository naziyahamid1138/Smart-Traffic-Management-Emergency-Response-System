public class Location implements Trackable {

    private String locationId;
    private String locationName;
    private int vehicleCount;
    private String trafficDensity;

    public Location() {
        this("L000", "Unknown", 0);
    }

    public Location(String locationId, String locationName,
                    int vehicleCount) {

        this.locationId = locationId;
        this.locationName = locationName;
        this.vehicleCount = vehicleCount;

        updateDensity();
    }

    public String getLocationId() {
        return locationId;
    }

    public void setLocationId(String locationId) {
        this.locationId = locationId;
    }

    @Override
    public String getLocation() {
        return locationName;
    }

    @Override
    public void updateLocation(String location) {
        this.locationName = location;
    }

    public int getVehicleCount() {
        return vehicleCount;
    }

    public void setVehicleCount(int vehicleCount) {
        this.vehicleCount = vehicleCount;
        updateDensity();
    }

    public String getTrafficDensity() {
        return trafficDensity;
    }

    private void updateDensity() {

        if (vehicleCount <= 35) {
            trafficDensity = "LOW";
        } else if (vehicleCount <= 70) {
            trafficDensity = "MEDIUM";
        } else {
            trafficDensity = "HIGH";
        }
    }

    @Override
    public String toString() {
        return "Location ID: " + locationId +
                "\nLocation: " + locationName +
                "\nVehicles: " + vehicleCount +
                "\nTraffic Density: " + trafficDensity;
    }
}