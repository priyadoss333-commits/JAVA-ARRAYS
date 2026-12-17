import java.util.Arrays;

public class NestedGridIntegrity {
    public static boolean areSheetsEqual(Object[][] a, Object[][] b) {
        return Arrays.deepEquals(a, b);
    }

    public static int sheetDigest(Object[][] grid) {
        return Arrays.deepHashCode(grid);
    }

    public static void main(String[] args) {
        Object[][] first = {
            {"Name", "Score", new Object[]{1, 2.5}},
            {"Ravi", 95, new Object[]{"Pass", 4.0}}
        };
        Object[][] second = {
            {"Name", "Score", new Object[]{1, 2.5}},
            {"Ravi", 95, new Object[]{"Pass", 4.0}}
        };

        System.out.println("Equal: " + areSheetsEqual(first, second));
        System.out.println("Digests equal: " +
            (sheetDigest(first) == sheetDigest(second)));
    }
}
