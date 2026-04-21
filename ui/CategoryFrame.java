package ui;

import javax.swing.*;

public class CategoryFrame extends JFrame {

    public CategoryFrame() {
        setTitle("Select Category");
        setSize(300,200);
        setLayout(null);

        JButton java = new JButton("JAVA");
        JButton python = new JButton("PYTHON");

        java.setBounds(80,40,120,30);
        python.setBounds(80,90,120,30);

        add(java); add(python);

        java.addActionListener(e -> {
            new QuizFrame("JAVA");
            dispose();
        });

        python.addActionListener(e -> {
            new QuizFrame("PYTHON");
            dispose();
        });

        setVisible(true);
    }
}

