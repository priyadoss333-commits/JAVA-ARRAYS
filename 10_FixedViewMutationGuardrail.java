import java.util.Arrays;
import java.util.List;

public class FixedViewMutationGuardrail {
    public static void resetShiftRoster(String[] roster, String defaultRole) {
        if (roster == null || defaultRole == null)
            throw new IllegalArgumentException("Arguments cannot be null");
        Arrays.fill(roster, defaultRole);
    }

    public static void main(String[] args) {
        String[] roster = {"Manager", "Cashier", "Security"};
        resetShiftRoster(roster, "OPEN");

        List<String> view = Arrays.asList(roster);
        view.set(1, "Supervisor");
        System.out.println("Array after list.set: " + Arrays.toString(roster));

        try {
            view.add("New Worker");
        } catch (UnsupportedOperationException ex) {
            System.out.println("list.add() correctly threw UnsupportedOperationException");
        }
    }
}
