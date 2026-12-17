import java.util.Arrays;

public class LogWindowSlice {
    public static double[] extractWindow(double[] samples, int start, int end) {
        if (samples == null) throw new IllegalArgumentException("samples cannot be null");
        if (start < 0 || start > end || start > samples.length) {
            throw new IllegalArgumentException("Invalid window range");
        }
        return Arrays.copyOfRange(samples, start, end); // Pads beyond the array with 0.0
    }

    public static void main(String[] args) {
        double[] samples = {10.5, 20.5, 30.5};
        System.out.println(Arrays.toString(extractWindow(samples, 1, 5)));
    }
}
