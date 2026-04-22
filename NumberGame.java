import java.util.Random;
import java.util.Scanner;

/**
 * ============================================================
 *  TASK 1 — NUMBER GAME
 *  Features:
 *   1. Random number in range 1–100
 *   2. Prompt user to guess
 *   3. Feedback: correct / too high / too low
 *   4. Repeat until correct
 *   5. Limited attempts (max 7 per round)
 *   6. Multiple rounds (play again option)
 *   7. Score display (attempts taken + rounds won)
 * ============================================================
 */
public class NumberGame {

    // ── Constants ────────────────────────────────────────────
    private static final int MIN_RANGE     = 1;
    private static final int MAX_RANGE     = 100;
    private static final int MAX_ATTEMPTS  = 7;

    // ── Entry point ──────────────────────────────────────────
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random  random  = new Random();

        int totalRoundsPlayed = 0;
        int totalRoundsWon    = 0;
        int totalAttempts     = 0;

        printBanner();

        // ── Multi-round loop ─────────────────────────────────
        boolean keepPlaying = true;

        while (keepPlaying) {
            totalRoundsPlayed++;

            // Feature 1 ─ Generate a secret number
            int secretNumber = random.nextInt(MAX_RANGE - MIN_RANGE + 1) + MIN_RANGE;
            int attemptsLeft = MAX_ATTEMPTS;
            boolean won      = false;

            System.out.println("\n╔══════════════════════════════════════╗");
            System.out.printf ("║       Round %-3d  — Good luck!        ║%n", totalRoundsPlayed);
            System.out.println("╚══════════════════════════════════════╝");
            System.out.printf("  I've picked a number between %d and %d.%n", MIN_RANGE, MAX_RANGE);
            System.out.printf("  You have %d attempts. Let's go!%n%n", MAX_ATTEMPTS);

            // ── Single-round loop ─────────────────────────────
            while (attemptsLeft > 0 && !won) {

                // Feature 2 ─ Prompt for a guess
                System.out.printf("  [Attempt %d/%d] Your guess: ",
                        (MAX_ATTEMPTS - attemptsLeft + 1), MAX_ATTEMPTS);

                // Input validation
                while (!scanner.hasNextInt()) {
                    System.out.print("  Please enter a valid integer: ");
                    scanner.next();
                }
                int guess = scanner.nextInt();

                // Range validation
                if (guess < MIN_RANGE || guess > MAX_RANGE) {
                    System.out.printf("  ⚠  Please guess between %d and %d.%n%n",
                            MIN_RANGE, MAX_RANGE);
                    continue;          // does NOT consume an attempt
                }

                attemptsLeft--;
                totalAttempts++;

                // Feature 3 ─ Compare and give feedback
                if (guess == secretNumber) {
                    won = true;
                    int usedAttempts = MAX_ATTEMPTS - attemptsLeft;
                    System.out.println();
                    System.out.println("  ✔  Correct! The number was " + secretNumber + ".");
                    System.out.printf ("  You got it in %d attempt%s.%n",
                            usedAttempts, usedAttempts == 1 ? "" : "s");

                } else if (guess < secretNumber) {
                    System.out.println("  ↑  Too low! Try higher.");
                    printAttemptsLeft(attemptsLeft);

                } else {
                    System.out.println("  ↓  Too high! Try lower.");
                    printAttemptsLeft(attemptsLeft);
                }
                System.out.println();
            }

            // Feature 4 ─ Outcome after loop ends
            if (won) {
                totalRoundsWon++;
            } else {
                System.out.println("  ✘  Out of attempts! The number was " + secretNumber + ".");
            }

            // Feature 6 ─ Play again?
            System.out.print("\n  Play another round? (yes / no): ");
            scanner.nextLine();                      // consume leftover newline
            String answer = scanner.nextLine().trim().toLowerCase();
            keepPlaying = answer.equals("yes") || answer.equals("y");
        }

        // Feature 7 ─ Final score display
        printScore(totalRoundsPlayed, totalRoundsWon, totalAttempts);
        scanner.close();
    }

    // ── Helper: print attempts remaining bar ─────────────────
    private static void printAttemptsLeft(int left) {
        if (left == 0) {
            System.out.println("  ⚡ Last attempt coming up...");
        } else {
            System.out.printf("  Attempts remaining: %d%n", left);
        }
    }

    // ── Helper: ASCII banner ─────────────────────────────────
    private static void printBanner() {
        System.out.println("╔══════════════════════════════════════════╗");
        System.out.println("║                                          ║");
        System.out.println("║        TASK 1 — NUMBER GAME              ║");
        System.out.println("║      Guess the number (1 – 100)          ║");
        System.out.println("║                                          ║");
        System.out.println("╚══════════════════════════════════════════╝");
    }

    // ── Helper: final score ───────────────────────────────────
    private static void printScore(int played, int won, int attempts) {
        System.out.println("\n╔══════════════════════════════════════════╗");
        System.out.println("║              FINAL SCORE                 ║");
        System.out.println("╠══════════════════════════════════════════╣");
        System.out.printf ("║  Rounds played  : %-23d ║%n", played);
        System.out.printf ("║  Rounds won     : %-23d ║%n", won);
        System.out.printf ("║  Rounds lost    : %-23d ║%n", (played - won));
        System.out.printf ("║  Total guesses  : %-23d ║%n", attempts);
        if (won > 0) {
            double avg = (double) attempts / won;
            System.out.printf("║  Avg attempts/win: %-22.1f ║%n", avg);
        }
        System.out.printf ("║  Win rate       : %-22s ║%n",
                played > 0 ? String.format("%.0f%%", (won * 100.0) / played) : "N/A");
        System.out.println("╚══════════════════════════════════════════╝");
        System.out.println("  Thanks for playing! Goodbye. 👋");
    }
}