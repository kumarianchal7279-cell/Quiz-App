package ui;

import javax.swing.*;
import model.Question;
import service.QuizService;
import java.util.List;

public class QuizFrame extends JFrame {

    private List<Question> questions;
    private int index = 0;
    private int[] answers;
    private int timeLeft = 60;

    private JLabel question, progress, timer;
    private JRadioButton[] options;
    private ButtonGroup group;

    public QuizFrame(String category) {
        questions = QuizService.getQuestions(category);
        answers = new int[questions.size()];
        for (int i=0;i<answers.length;i++) answers[i]=-1;

        setTitle("Quiz");
        setSize(500,350);
        setLayout(null);

        question = new JLabel();
        progress = new JLabel();
        timer = new JLabel("Time: 60");

        question.setBounds(20,20,450,30);
        progress.setBounds(20,50,200,20);
        timer.setBounds(380,50,100,20);

        add(question); add(progress); add(timer);

        options = new JRadioButton[4];
        group = new ButtonGroup();

        for (int i=0;i<4;i++) {
            options[i] = new JRadioButton();
            options[i].setBounds(20,80+i*30,400,25);
            group.add(options[i]);
            add(options[i]);
        }

        JButton prev = new JButton("Previous");
        JButton next = new JButton("Next");

        prev.setBounds(120,230,100,30);
        next.setBounds(260,230,100,30);

        add(prev); add(next);

        loadQuestion();

        Timer t = new Timer(1000, e -> {
            timeLeft--;
            timer.setText("Time: " + timeLeft);
            if (timeLeft == 0) {
                ((Timer)e.getSource()).stop();
                finishQuiz();
            }
        });
        t.start();

        next.addActionListener(e -> {
            saveAnswer();
            if (++index < questions.size()) loadQuestion();
            else finishQuiz();
        });

        prev.addActionListener(e -> {
            saveAnswer();
            if (index > 0) {
                index--;
                loadQuestion();
            }
        });

        setVisible(true);
    }

    private void loadQuestion() {
        group.clearSelection();
        Question q = questions.get(index);
        question.setText(q.getQuestion());
        progress.setText("Question " + (index+1) + " of " + questions.size());

        for (int i=0;i<4;i++)
            options[i].setText(q.getOptions()[i]);

        if (answers[index] != -1)
            options[answers[index]].setSelected(true);
    }

    private void saveAnswer() {
        for (int i=0;i<4;i++)
            if (options[i].isSelected())
                answers[index] = i;
    }

    private void finishQuiz() {
        int score = 0;
        for (int i=0;i<questions.size();i++)
            if (answers[i] == questions.get(i).getCorrectIndex())
                score++;
        new ResultFrame(score, questions.size());
        dispose();
    }
}
