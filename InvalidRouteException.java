public class InvalidRouteException
        extends Exception {

    public InvalidRouteException() {
        super("No valid route found.");
    }

    public InvalidRouteException(String message) {
        super(message);
    }
}