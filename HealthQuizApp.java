package healthquiz;

import java.util.*;

/**
 * ══════════════════════════════════════════════════
 *           HEALTH QUIZ APPLICATION
 *   A console-based health knowledge quiz in Java
 * ══════════════════════════════════════════════════
 *
 * Features:
 *  - 43 questions across 5 health categories
 *  - 4 quiz modes: Full / Category / Quick / Difficulty
 *  - Instant feedback with explanations
 *  - Detailed score report with grade & health status
 *  - Category-wise performance breakdown
 */
public class HealthQuizApp {

    private static final Scanner scanner = new Scanner(System.in);
    private static final QuizEngine engine = new QuizEngine();

    // ANSI colour codes (work on most modern terminals)
    private static final String RESET  = "\033[0m";
    private static final String GREEN  = "\033[32m";
    private static final String RED    = "\033[31m";
    private static final String YELLOW = "\033[33m";
    private static final String CYAN   = "\033[36m";
    private static final String BOLD   = "\033[1m";
    private static final String WHITE  = "\033[97m";

    // ─────────────────────────────────────────────────────
    // ENTRY POINT
    // ─────────────────────────────────────────────────────

    public static void main(String[] args) {
        printWelcomeBanner();
        boolean running = true;

        while (running) {
            printMainMenu();
            int choice = readInt(1, 5);

            switch (choice) {
                case 1 -> {
                    engine.startFullQuiz();
                    runQuizSession();
                }
                case 2 -> {
                    startCategoryMode();
                    runQuizSession();
                }
                case 3 -> {
                    engine.startQuickQuiz(10);
                    runQuizSession();
                }
                case 4 -> {
                    startDifficultyMode();
                    runQuizSession();
                }
                case 5 -> {
                    System.out.println(CYAN + "\n  Stay healthy! Goodbye. 👋" + RESET);
                    running = false;
                }
            }
        }
        scanner.close();
    }

    // ─────────────────────────────────────────────────────
    // MENU HELPERS
    // ─────────────────────────────────────────────────────

    private static void printWelcomeBanner() {
        System.out.println(CYAN + BOLD);
        System.out.println("  ╔════════════════════════════════════════════════╗");
        System.out.println("  ║         🩺  HEALTH QUIZ APPLICATION  🩺        ║");
        System.out.println("  ║   Test your knowledge on Health & Wellness     ║");
        System.out.println("  ╚════════════════════════════════════════════════╝" + RESET);
        engine.printDatasetStats();
        pressEnter();
    }

    private static void printMainMenu() {
        System.out.println(BOLD + "\n  ╔══════════ MAIN MENU ══════════╗" + RESET);
        System.out.println("  ║  1. Full Quiz (all questions)  ║");
        System.out.println("  ║  2. Category Quiz              ║");
        System.out.println("  ║  3. Quick Quiz  (10 Qs)        ║");
        System.out.println("  ║  4. Difficulty Quiz            ║");
        System.out.println("  ║  5. Exit                       ║");
        System.out.println("  ╚════════════════════════════════╝");
        System.out.print(YELLOW + "  Enter choice: " + RESET);
    }

    private static void startCategoryMode() {
        List<String> categories = engine.getCategories();
        System.out.println(BOLD + "\n  Select Category:" + RESET);
        for (int i = 0; i < categories.size(); i++) {
            System.out.printf("    %d. %s%n", i + 1, categories.get(i));
        }
        System.out.print(YELLOW + "  Enter choice: " + RESET);
        int idx = readInt(1, categories.size()) - 1;
        engine.startCategoryQuiz(categories.get(idx));
    }

    private static void startDifficultyMode() {
        System.out.println(BOLD + "\n  Select Difficulty:" + RESET);
        System.out.println("    1. EASY");
        System.out.println("    2. MEDIUM");
        System.out.println("    3. HARD");
        System.out.print(YELLOW + "  Enter choice: " + RESET);
        String[] levels = {"EASY", "MEDIUM", "HARD"};
        String level = levels[readInt(1, 3) - 1];
        engine.startDifficultyQuiz(level);
    }

    // ─────────────────────────────────────────────────────
    // QUIZ SESSION RUNNER
    // ─────────────────────────────────────────────────────

    private static void runQuizSession() {
        System.out.println(GREEN + "\n  ✔  Quiz started! Answer each question (1-4)." + RESET);
        System.out.println("  Type 0 at any time to quit the quiz.\n");
        pressEnter();

        while (engine.hasNext()) {
            Question q = engine.currentQuestion();
            printQuestion(q);

            System.out.print(YELLOW + "  Your answer: " + RESET);
            int answer = readIntWithQuit(1, 4);
            if (answer == -1) {
                System.out.println(YELLOW + "\n  Quiz aborted." + RESET);
                return;
            }

            boolean correct = engine.submitAnswer(answer);
            printFeedback(correct, q);
        }

        QuizResult result = engine.finishQuiz();
        printResults(result);
    }

    private static void printQuestion(Question q) {
        System.out.println();
        System.out.printf(BOLD + "  ─── Question %d / %d  [%s | %s] ───%n" + RESET,
            engine.getCurrentNumber(), engine.getTotalQuestions(),
            q.getCategory(), q.getDifficulty());
        System.out.println();
        System.out.println("  " + q.getQuestionText());
        System.out.println();
        String[] opts = q.getOptions();
        char[] labels = {'A', 'B', 'C', 'D'};
        for (int i = 0; i < opts.length; i++) {
            System.out.printf("    %c) %s%n", labels[i], opts[i]);
        }
        System.out.println();
    }

    private static void printFeedback(boolean correct, Question q) {
        if (correct) {
            System.out.println(GREEN + "\n  ✔  Correct! Well done!" + RESET);
        } else {
            System.out.println(RED + "\n  ✘  Incorrect!" + RESET);
            System.out.println(WHITE + "  ► Correct answer: " + GREEN + q.getCorrectAnswer() + RESET);
        }
        System.out.println(CYAN + "  💡 " + q.getExplanation() + RESET);
        pressEnter();
    }

    // ─────────────────────────────────────────────────────
    // RESULTS DISPLAY
    // ─────────────────────────────────────────────────────

    private static void printResults(QuizResult r) {
        System.out.println(BOLD + CYAN);
        System.out.println("\n  ╔════════════════════════════════════════╗");
        System.out.println("  ║            QUIZ COMPLETE! 🎉            ║");
        System.out.println("  ╚════════════════════════════════════════╝" + RESET);

        System.out.printf("%n  %-22s %d / %d%n",  "Questions Answered:",
            r.getTotalQuestions(), r.getTotalQuestions());
        System.out.printf("  %-22s " + GREEN + "%d%n" + RESET,  "Correct:",  r.getCorrectAnswers());
        System.out.printf("  %-22s " + RED   + "%d%n" + RESET,  "Incorrect:", r.getWrongAnswers());
        System.out.printf("  %-22s %.1f%%%n",      "Score:",    r.getPercentage());
        System.out.printf("  %-22s %d seconds%n",  "Time Taken:", r.getTimeTaken());
        System.out.printf("  %-22s " + BOLD + "%s%n" + RESET, "Grade:",      r.getGrade());
        System.out.printf("  %-22s " + BOLD + "%s%n" + RESET, "Status:",     r.getHealthStatus());

        // Category breakdown
        System.out.println(BOLD + "\n  ── Category Breakdown ──" + RESET);
        r.getCategoryStats().forEach((cat, stats) -> {
            int correct = stats[0], total = stats[1];
            double pct = total == 0 ? 0 : correct * 100.0 / total;
            String bar = buildBar(pct, 20);
            System.out.printf("  %-20s %s %d/%d (%.0f%%)%n", cat, bar, correct, total, pct);
        });

        // Areas to improve
        if (!r.getIncorrectTopics().isEmpty()) {
            System.out.println(BOLD + "\n  ── Areas to Improve ──" + RESET);
            int max = Math.min(5, r.getIncorrectTopics().size());
            for (int i = 0; i < max; i++) {
                System.out.println("  • " + r.getIncorrectTopics().get(i));
            }
        }

        System.out.println(CYAN + "\n  Keep learning and stay healthy! 💚" + RESET);
        pressEnter();
    }

    private static String buildBar(double pct, int width) {
        int filled = (int) (pct / 100.0 * width);
        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < width; i++) sb.append(i < filled ? "█" : "░");
        sb.append("]");
        return sb.toString();
    }

    // ─────────────────────────────────────────────────────
    // INPUT UTILITIES
    // ─────────────────────────────────────────────────────

    private static int readInt(int min, int max) {
        while (true) {
            try {
                int val = Integer.parseInt(scanner.nextLine().trim());
                if (val >= min && val <= max) return val;
                System.out.printf(RED + "  Please enter a number between %d and %d: " + RESET, min, max);
            } catch (NumberFormatException e) {
                System.out.print(RED + "  Invalid input. Enter a number: " + RESET);
            }
        }
    }

    /** Reads int in [min, max], or -1 if user types 0 (quit). */
    private static int readIntWithQuit(int min, int max) {
        while (true) {
            try {
                int val = Integer.parseInt(scanner.nextLine().trim());
                if (val == 0) return -1;
                if (val >= min && val <= max) return val;
                System.out.printf(RED + "  Please enter %d-%d (or 0 to quit): " + RESET, min, max);
            } catch (NumberFormatException e) {
                System.out.print(RED + "  Invalid input. Enter a number: " + RESET);
            }
        }
    }

    private static void pressEnter() {
        System.out.print(CYAN + "\n  [Press ENTER to continue] " + RESET);
        scanner.nextLine();
    }
}
