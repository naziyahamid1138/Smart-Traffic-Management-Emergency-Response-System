public class EmergencySignal extends RoadSignal {

    private boolean emergencyActive;

    public EmergencySignal() {
        this("ES000", "Unknown", 0);
    }

    public EmergencySignal(String signalId, String location,
                           int vehicleCount) {

        super(signalId, location, vehicleCount);

        emergencyActive = false;
    }

    public boolean isEmergencyActive() {
        return emergencyActive;
    }

    public void activateEmergency() {
        emergencyActive = true;
        changeState("GREEN");

        System.out.println(
                "Emergency signal GREEN at " + getLocation()
        );
    }

    public void deactivateEmergency() {
        emergencyActive = false;
        changeState("RED");

        System.out.println(
                "Emergency mode completed."
        );
    }

    @Override
    public void changeState(String newState) {
        super.changeState(newState);
    }

    @Override
    public String toString() {
        return super.toString() +
                "\nEmergency Active: " + emergencyActive;
    }
}