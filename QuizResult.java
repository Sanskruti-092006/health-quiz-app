package healthquiz;

import java.util.*;

/**
 * Stores and analyses the results of a completed quiz session.
 */
public class QuizResult {

    private int totalQuestions;
    private int correctAnswers;
    private long timeTakenSeconds;
    private Map<String, int[]> categoryStats; // category -> [correct, total]
    private List<String> incorrectTopics;

    public QuizResult() {
        categoryStats = new LinkedHashMap<>();
        incorrectTopics = new ArrayList<>();
    }

    public void recordAnswer(Question question, boolean isCorrect) {
        String cat = question.getCategory();
        categoryStats.putIfAbsent(cat, new int[]{0, 0});
        categoryStats.get(cat)[1]++;
        totalQuestions++;
        if (isCorrect) {
            categoryStats.get(cat)[0]++;
            correctAnswers++;
        } else {
            incorrectTopics.add(question.getCategory() + ": " + question.getQuestionText());
        }
    }

    public void setTimeTaken(long seconds) {
        this.timeTakenSeconds = seconds;
    }

    public int getTotalQuestions()  { return totalQuestions; }
    public int getCorrectAnswers()  { return correctAnswers; }
    public int getWrongAnswers()    { return totalQuestions - correctAnswers; }
    public long getTimeTaken()      { return timeTakenSeconds; }
    public Map<String, int[]> getCategoryStats() { return categoryStats; }
    public List<String> getIncorrectTopics()     { return incorrectTopics; }

    public double getPercentage() {
        if (totalQuestions == 0) return 0.0;
        return (correctAnswers * 100.0) / totalQuestions;
    }

    public String getGrade() {
        double pct = getPercentage();
        if (pct >= 90) return "A+ (Excellent!)";
        if (pct >= 75) return "A  (Very Good)";
        if (pct >= 60) return "B  (Good)";
        if (pct >= 45) return "C  (Average)";
        if (pct >= 30) return "D  (Below Average)";
        return                 "F  (Needs Improvement)";
    }

    public String getHealthStatus() {
        double pct = getPercentage();
        if (pct >= 90) return "Health Champion 🏆";
        if (pct >= 75) return "Health Enthusiast 💪";
        if (pct >= 60) return "Health Aware 😊";
        if (pct >= 45) return "Health Learner 📚";
        return                "Health Novice 🌱";
    }
}
