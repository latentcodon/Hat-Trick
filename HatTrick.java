import java.util.Locale;
import java.util.SplittableRandom;

/** Seeded command-line edition of the 13-space game. */
public final class HatTrick {
    static boolean dealerWins(SplittableRandom random, boolean reroll) {
        int position = 6;
        while (position > 0 && position < 12) {
            int player = random.nextInt(1, 7);
            int dealer;
            do {
                dealer = random.nextInt(1, 7);
            } while (reroll && dealer == 3);
            position += dealer - player;
        }
        return position >= 12;
    }

    public static void main(String[] args) {
        long games = args.length == 0 ? 100_000L : Long.parseLong(args[0]);
        long seed = args.length < 2 ? 2026L : Long.parseLong(args[1]);
        if (games < 1 || games > 2_000_000_000L || args.length > 3 ||
                (args.length == 3 && !args[2].equals("fair"))) {
            throw new IllegalArgumentException("Use 1 to 2000000000 games, optional seed and optional fair");
        }
        boolean reroll = args.length < 3;
        SplittableRandom random = new SplittableRandom(seed);
        long wins = 0;
        for (long g = 0; g < games; g++) {
            if (dealerWins(random, reroll)) wins++;
        }
        double estimate = (double) wins / games;
        double exact = reroll ? 149335895352805.0 / 268735661815867.0 : 0.5;
        System.out.printf(Locale.ROOT, "Seed %d | %s | %d of %d dealer wins%n",
                seed, reroll ? "reroll 3" : "fair dice", wins, games);
        System.out.printf(Locale.ROOT, "Simulated %.6f%% | theoretical %.6f%% | gap %+.6f percentage points%n",
                estimate * 100, exact * 100, (estimate - exact) * 100);
    }
}
