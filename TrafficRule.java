public class TrafficRule {

    public TrafficRule() {
    }

    public TrafficRule(String ruleName) {
        System.out.println("Rule: " + ruleName);
    }

    public boolean isValidSignal(String state) {

        return state.equals("RED") ||
                state.equals("YELLOW") ||
                state.equals("GREEN");
    }

    public boolean emergencyHasPriority() {
        return true;
    }

    public void displayRules() {

        System.out.println("===== TRAFFIC RULES =====");
        System.out.println("RED    -> STOP");
        System.out.println("YELLOW -> SLOW DOWN");
        System.out.println("GREEN  -> GO");
        System.out.println(
                "Emergency vehicles get priority."
        );
    }

    @Override
    public String toString() {
        return "Basic Traffic Rules System";
    }
}