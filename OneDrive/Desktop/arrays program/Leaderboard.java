
import java.util.Arrays;

public class Leaderboard {

    public static void rankPlayers(String[] players, int[] scores) {

        if (players.length != scores.length) {
            throw new IllegalArgumentException("Array lengths must match");
        }

        Integer[] indexes = new Integer[players.length];

        for (int i = 0; i < indexes.length; i++) {
            indexes[i] = i;
        }

        Arrays.sort(indexes, (a, b) -> {

            int result = Integer.compare(scores[b], scores[a]);

            if (result == 0) {
                return players[a].compareToIgnoreCase(players[b]);
            }

            return result;
        });

        String[] sorted = new String[players.length];

        for (int i = 0; i < indexes.length; i++) {
            sorted[i] = players[indexes[i]];
        }

        System.arraycopy(sorted, 0, players, 0, players.length);
    }

    public static void main(String[] args) {

        String[] players = {"John", "alice", "BOB", "David"};
        int[] scores = {80, 95, 95, 70};

        rankPlayers(players, scores);

        System.out.println(Arrays.toString(players));
    }
}
