import java.util.Arrays;

public class LazySlotPopulation {
    public static void initWorkerIds(String[] workerIds, String prefix) {
        if (workerIds == null || prefix == null)
            throw new IllegalArgumentException("Arguments cannot be null");

        java.util.function.IntFunction<String> generator =
            i -> prefix + String.format("%03d", i);

        if (workerIds.length >= 10_000)
            Arrays.parallelSetAll(workerIds, generator);
        else
            Arrays.setAll(workerIds, generator);
    }

    public static void main(String[] args) {
        String[] workerIds = new String[5];
        initWorkerIds(workerIds, "worker-");
        System.out.println(Arrays.toString(workerIds));
    }
}
