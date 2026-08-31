import java.util.ArrayList;

public class Junction {

    private String junctionId;
    private String location;
    private ArrayList<TrafficSignal> signals;

    public Junction() {
        this("J000", "Unknown");
    }

    public Junction(String junctionId, String location) {

        this.junctionId = junctionId;
        this.location = location;
        this.signals = new ArrayList<>();
    }

    public String getJunctionId() {
        return junctionId;
    }

    public String getLocation() {
        return location;
    }

    public void addSignal(TrafficSignal signal) {
        signals.add(signal);
    }

    public void removeSignal(TrafficSignal signal) {
        signals.remove(signal);
    }

    public ArrayList<TrafficSignal> getSignals() {
        return signals;
    }

    public int getSignalCount() {
        return signals.size();
    }

    @Override
    public String toString() {

        return "Junction ID: " + junctionId +
                "\nLocation: " + location +
                "\nNumber of Signals: " + signals.size();
    }
}