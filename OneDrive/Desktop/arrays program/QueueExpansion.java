
import java.util.Arrays;

public class QueueExpansion {

    static class Event {
        String name;

        Event(String name) {
            this.name = name;
        }
    }

    public static Event[] growQueue(Event[] current, int newCapacity) {

        if (newCapacity < current.length) {
            throw new IllegalArgumentException("Capacity cannot decrease");
        }

        return Arrays.copyOf(current, newCapacity);
    }

    public static void main(String[] args) {

        Event[] events = {
                new Event("Event1"),
                new Event("Event2")
        };

        Event[] result = growQueue(events, 5);

        System.out.println("New Capacity: " + result.length);

        System.out.println("New Slot: " + result[4]);
    }
}
