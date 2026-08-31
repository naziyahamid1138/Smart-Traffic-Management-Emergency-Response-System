public abstract class TrafficSignal {

    protected String signalId;
    protected String location;
    protected String state;
    protected boolean on;

    public TrafficSignal() {
        this("S000", "Unknown");
    }

    public TrafficSignal(String signalId, String location) {
        this.signalId = signalId;
        this.location = location;
        this.state = "RED";
        this.on = true;
    }

    public String getSignalId() {
        return signalId;
    }

    public String getLocation() {
        return location;
    }

    public String getState() {
        return state;
    }

    public boolean isOn() {
        return on;
    }

    public void switchOn() {
        on = true;
    }

    public void switchOff() {
        on = false;
    }

    public abstract void changeState(String newState);

    @Override
    public String toString() {
        return "Signal ID: " + signalId +
                "\nLocation: " + location +
                "\nState: " + state +
                "\nON: " + on;
    }
}