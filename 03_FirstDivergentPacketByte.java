import java.util.Arrays;

public class FirstDivergentPacketByte {
    // Returns -1 if identical. If one array is a prefix, returns the shorter array's length.
    public static int firstDiffIndex(byte[] primary, byte[] replica) {
        if (primary == null || replica == null)
            throw new IllegalArgumentException("Arrays cannot be null");
        return Arrays.mismatch(primary, replica);
    }

    public static void main(String[] args) {
        byte[] a = {1, 2, 3, 4};
        byte[] b = {1, 2, 9, 4};
        byte[] c = {1, 2, 3, 4};
        byte[] prefix = {1, 2};
        System.out.println(firstDiffIndex(a, b));      // 2
        System.out.println(firstDiffIndex(a, c));      // -1
        System.out.println(firstDiffIndex(a, prefix)); // 2: prefix ends here
    }
}
