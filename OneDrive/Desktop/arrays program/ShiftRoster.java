
import java.util.Arrays;
import java.util.List;

public class ShiftRoster {

    public static void resetShiftRoster(String[] roster, String defaultRole) {

        Arrays.fill(roster, defaultRole);
    }

    public static void main(String[] args) {

        String[] roster = {"Manager", "Developer", "Tester"};

        resetShiftRoster(roster, "OPEN");

        List<String> list = Arrays.asList(roster);

        list.set(1, "ADMIN");

        System.out.println("Updated Roster: " +
                Arrays.toString(roster));

        try {
            list.add("Employee");
        } catch (UnsupportedOperationException e) {
            System.out.println("Add Operation Not Allowed");
        }
    }
}
