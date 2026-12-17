import java.util.Arrays;

public class BulkPriceAdjustment {
    public static double[] computeDailyBalances(double initialCapital, double[] factors) {
        if (!Double.isFinite(initialCapital) || factors == null)
            throw new IllegalArgumentException("Capital must be finite and factors cannot be null");

        double[] balances = Arrays.copyOf(factors, factors.length);
        if (!Arrays.stream(balances).allMatch(Double::isFinite))
            throw new IllegalArgumentException("All factors must be finite");

        Arrays.parallelPrefix(balances, (a, b) -> a * b);
        for (int i = 0; i < balances.length; i++) {
            balances[i] *= initialCapital;
            if (!Double.isFinite(balances[i]))
                throw new ArithmeticException("Balance overflow at index " + i);
        }
        return balances;
    }

    public static void main(String[] args) {
        double[] factors = {1.01, 0.99, 1.02};
        System.out.println(Arrays.toString(computeDailyBalances(1000.0, factors)));
    }
}
