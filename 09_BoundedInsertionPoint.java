import java.util.Arrays;

public class BoundedInsertionPoint {
    public static int findOrInsertionSlot(long[] timestamps,
                                          int fromIndex, int toIndex,
                                          long targetKey) {
        if (timestamps == null) throw new IllegalArgumentException("Array cannot be null");
        int result = Arrays.binarySearch(timestamps, fromIndex, toIndex, targetKey);
        return result >= 0 ? result : -(result + 1);
    }

    public static void main(String[] args) {
        long[] timestamps = {10, 20, 30, 40, 50, 60};
        System.out.println(findOrInsertionSlot(timestamps, 1, 5, 35)); // 3
        System.out.println(findOrInsertionSlot(timestamps, 1, 5, 40)); // 3
    }
}
