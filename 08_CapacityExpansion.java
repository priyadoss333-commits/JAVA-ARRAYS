import java.util.Arrays;

public class CapacityExpansion {
    static class Event {
        String message;
        Event(String message) { this.message = message; }
        public String toString() { return message; }
    }

    public static Event[] growQueue(Event[] current, int newCapacity) {
        if (current == null) throw new IllegalArgumentException("Current array cannot be null");
        if (newCapacity < current.length)
            throw new IllegalArgumentException("New capacity cannot be smaller");
        return Arrays.copyOf(current, newCapacity);
    }

    public static void main(String[] args) {
        Event[] queue = {new Event("Login"), new Event("Logout")};
        Event[] expanded = growQueue(queue, 4);
        System.out.println(Arrays.toString(expanded));
    }
}
