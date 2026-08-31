public class EmergencyRequestException
        extends Exception {

    public EmergencyRequestException() {
        super("Invalid emergency request.");
    }

    public EmergencyRequestException(String message) {
        super(message);
    }
}