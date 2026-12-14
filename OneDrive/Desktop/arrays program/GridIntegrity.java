
import java.util.Arrays;

public class GridIntegrity {

    public static boolean areSheetsEqual(Object[][] a, Object[][] b) {

        return Arrays.deepEquals(a, b);
    }

    public static int sheetDigest(Object[][] grid) {

        return Arrays.deepHashCode(grid);
    }

    public static void main(String[] args) {

        Object[][] a = {
                {"Java", 100, new Object[]{"A", 10}},
                {"Python", 200, new Object[]{"B", 20}}
        };

        Object[][] b = {
                {"Java", 100, new Object[]{"A", 10}},
                {"Python", 200, new Object[]{"B", 20}}
        };

        System.out.println("Sheets Equal: " + areSheetsEqual(a, b));

        System.out.println("Digest A: " + sheetDigest(a));

        System.out.println("Digest B: " + sheetDigest(b));
    }
}
