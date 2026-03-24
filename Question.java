package healthquiz;

/**
 * Represents a single quiz question with options and metadata.
 */
public class Question {
    private int id;
    private String category;
    private String difficulty;  // EASY, MEDIUM, HARD
    private String questionText;
    private String[] options;   // 4 options: A, B, C, D
    private int correctOptionIndex; // 0-based index
    private String explanation;

    public Question(int id, String category, String difficulty,
                    String questionText, String[] options,
                    int correctOptionIndex, String explanation) {
        this.id = id;
        this.category = category;
        this.difficulty = difficulty;
        this.questionText = questionText;
        this.options = options;
        this.correctOptionIndex = correctOptionIndex;
        this.explanation = explanation;
    }

    // Getters
    public int getId()                  { return id; }
    public String getCategory()         { return category; }
    public String getDifficulty()       { return difficulty; }
    public String getQuestionText()     { return questionText; }
    public String[] getOptions()        { return options; }
    public int getCorrectOptionIndex()  { return correctOptionIndex; }
    public String getExplanation()      { return explanation; }
    public String getCorrectAnswer()    { return options[correctOptionIndex]; }

    @Override
    public String toString() {
        return String.format("[%s | %s] %s", category, difficulty, questionText);
    }
}
