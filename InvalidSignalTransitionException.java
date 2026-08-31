public class InvalidSignalTransitionException
        extends Exception {

    public InvalidSignalTransitionException() {
        super("Invalid traffic signal transition.");
    }

    public InvalidSignalTransitionException(String message) {
        super(message);
    }
}