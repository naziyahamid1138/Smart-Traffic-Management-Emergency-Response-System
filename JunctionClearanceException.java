public class JunctionClearanceException
        extends Exception {

    public JunctionClearanceException() {
        super("Junction cannot be cleared.");
    }

    public JunctionClearanceException(String message) {
        super(message);
    }
}