public class RoadCrossingRequest {

    private String requestId;
    private String location;
    private int peopleCount;
    private String status;

    public RoadCrossingRequest() {
        this("RC000", "Unknown", 0);
    }

    public RoadCrossingRequest(String requestId, String location, int peopleCount) {

        this.requestId = requestId;
        this.location = location;
        this.peopleCount = peopleCount;
        this.status = "PENDING";
    }

    public String getRequestId() {
        return requestId;
    }

    public String getLocation() {
        return location;
    }

    public int getPeopleCount() {
        return peopleCount;
    }

    public String getStatus() {
        return status;
    }

    public void approve() {
        status = "APPROVED";
    }

    public void reject() {
        status = "REJECTED";
    }

    @Override
    public String toString() {
        return "Crossing Request: " + requestId +
                "\nLocation: " + location +
                "\nPeople: " + peopleCount +
                "\nStatus: " + status;
    }
}