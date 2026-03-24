package healthquiz;

import java.util.*;

/**
 * Manages quiz session logic: question selection, shuffling, scoring.
 */
public class QuizEngine {

    public enum Mode {
        FULL,       // All 43 questions
        CATEGORY,   // Questions from one category
        QUICK,      // Random 10 questions
        DIFFICULTY  // Questions by difficulty level
    }

    private List<Question> allQuestions;
    private List<Question> sessionQuestions;
    private int currentIndex;
    private QuizResult result;
    private long startTime;

    public QuizEngine() {
        this.allQuestions = QuizDataset.getAllQuestions();
    }

    /** Prepare a FULL quiz (all questions, shuffled). */
    public void startFullQuiz() {
        sessionQuestions = new ArrayList<>(allQuestions);
        Collections.shuffle(sessionQuestions);
        init();
    }

    /** Prepare a quiz filtered by category. */
    public void startCategoryQuiz(String category) {
        sessionQuestions = new ArrayList<>();
        for (Question q : allQuestions) {
            if (q.getCategory().equalsIgnoreCase(category)) {
                sessionQuestions.add(q);
            }
        }
        Collections.shuffle(sessionQuestions);
        init();
    }

    /** Prepare a quick quiz with N random questions. */
    public void startQuickQuiz(int count) {
        List<Question> pool = new ArrayList<>(allQuestions);
        Collections.shuffle(pool);
        sessionQuestions = pool.subList(0, Math.min(count, pool.size()));
        sessionQuestions = new ArrayList<>(sessionQuestions); // make mutable copy
        init();
    }

    /** Prepare a quiz filtered by difficulty. */
    public void startDifficultyQuiz(String difficulty) {
        sessionQuestions = new ArrayList<>();
        for (Question q : allQuestions) {
            if (q.getDifficulty().equalsIgnoreCase(difficulty)) {
                sessionQuestions.add(q);
            }
        }
        Collections.shuffle(sessionQuestions);
        init();
    }

    private void init() {
        currentIndex = 0;
        result = new QuizResult();
        startTime = System.currentTimeMillis();
    }

    public boolean hasNext() {
        return currentIndex < sessionQuestions.size();
    }

    public Question currentQuestion() {
        return sessionQuestions.get(currentIndex);
    }

    /** Submit answer (1-4). Returns true if correct. */
    public boolean submitAnswer(int choice) {
        Question q = currentQuestion();
        boolean correct = (choice - 1) == q.getCorrectOptionIndex();
        result.recordAnswer(q, correct);
        currentIndex++;
        return correct;
    }

    public QuizResult finishQuiz() {
        long elapsed = (System.currentTimeMillis() - startTime) / 1000;
        result.setTimeTaken(elapsed);
        return result;
    }

    public int getCurrentNumber()  { return currentIndex + 1; }
    public int getTotalQuestions() { return sessionQuestions.size(); }

    /** Returns distinct category names in the dataset. */
    public List<String> getCategories() {
        Set<String> cats = new LinkedHashSet<>();
        for (Question q : allQuestions) cats.add(q.getCategory());
        return new ArrayList<>(cats);
    }

    /** Returns dataset statistics. */
    public void printDatasetStats() {
        Map<String, Integer> countByCat  = new LinkedHashMap<>();
        Map<String, Integer> countByDiff = new LinkedHashMap<>();
        for (Question q : allQuestions) {
            countByCat.merge(q.getCategory(), 1, Integer::sum);
            countByDiff.merge(q.getDifficulty(), 1, Integer::sum);
        }
        System.out.println("\n  Total questions in dataset: " + allQuestions.size());
        System.out.println("  By Category:");
        countByCat.forEach((k, v) -> System.out.printf("    %-20s %d%n", k, v));
        System.out.println("  By Difficulty:");
        countByDiff.forEach((k, v) -> System.out.printf("    %-10s %d%n", k, v));
    }
}
