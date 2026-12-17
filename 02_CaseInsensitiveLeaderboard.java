import java.util.Arrays;
import java.util.Comparator;

public class CaseInsensitiveLeaderboard {
    public static String[] rankPlayers(String[] players, int[] scores) {
        if (players == null || scores == null || players.length != scores.length)
            throw new IllegalArgumentException("Players and scores must have equal lengths");

        Integer[] indexes = new Integer[players.length];
        for (int i = 0; i < indexes.length; i++) indexes[i] = i;

        Arrays.sort(indexes, Comparator
            .<Integer>comparingInt(i -> scores[i]).reversed()
            .thenComparing(i -> players[i], String.CASE_INSENSITIVE_ORDER));

        String[] ranked = new String[players.length];
        for (int i = 0; i < indexes.length; i++) ranked[i] = players[indexes[i]];
        return ranked;
    }

    public static void main(String[] args) {
        String[] players = {"zara", "ALAN", "Ben", "alan"};
        int[] scores = {90, 100, 90, 100};
        System.out.println(Arrays.toString(rankPlayers(players, scores)));
        System.out.println("Original scores: " + Arrays.toString(scores));
    }
}
