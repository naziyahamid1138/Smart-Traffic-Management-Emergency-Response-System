public class RoadSignal extends TrafficSignal {

    private int vehicleCount;
    private int greenTime;

    public RoadSignal() {
        this("RS000", "Unknown", 0);
    }

    public RoadSignal(String signalId, String location,
                      int vehicleCount) {

        super(signalId, location);

        this.vehicleCount = vehicleCount;
        calculateGreenTime();
    }

    public int getVehicleCount() {
        return vehicleCount;
    }

    public void setVehicleCount(int vehicleCount) {
        this.vehicleCount = vehicleCount;
        calculateGreenTime();
    }

    public int getGreenTime() {
        return greenTime;
    }

    private void calculateGreenTime() {

        if (vehicleCount <= 35) {
            greenTime = 20;
        } else if (vehicleCount <= 70) {
            greenTime = 40;
        } else {
            greenTime = 60;
        }
    }

    @Override
    public void changeState(String newState) {

        if (newState.equals("RED") ||
                newState.equals("YELLOW") ||
                newState.equals("GREEN")) {

            state = newState;

        } else {
            System.out.println("Invalid signal state.");
        }
    }

    @Override
    public String toString() {
        return super.toString() +
                "\nVehicle Count: " + vehicleCount +
                "\nGreen Time: " + greenTime + " seconds";
    }
}