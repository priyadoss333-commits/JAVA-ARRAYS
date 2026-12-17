import java.util.Arrays;

public class UnsignedHeaderComparison {
    public static int compareUnsignedHeaders(byte[] left, byte[] right) {
        return Arrays.compareUnsigned(left, right);
    }

    public static void main(String[] args) {
        byte[] value200 = {(byte) 200};
        byte[] value50 = {(byte) 50};
        byte[] value127 = {(byte) 127};

        assert compareUnsignedHeaders(value200, value50) > 0;
        assert compareUnsignedHeaders(value200, value127) > 0;

        System.out.println("200 > 50: " +
            (compareUnsignedHeaders(value200, value50) > 0));
        System.out.println("200 > 127: " +
            (compareUnsignedHeaders(value200, value127) > 0));
    }
}
