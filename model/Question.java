package model;

public class Question {
    private String question;
    private String[] options;
    private int correctIndex;
    private String category;

    public Question(String question, String[] options, int correctIndex, String category) {
        this.question = question;
        this.options = options;
        this.correctIndex = correctIndex;
        this.category = category;
    }

    public String getQuestion() { return question; }
    public String[] getOptions() { return options; }
    public int getCorrectIndex() { return correctIndex; }
    public String getCategory() { return category; }
}
