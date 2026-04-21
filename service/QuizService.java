package service;

import model.Question;
import java.util.*;
import java.util.stream.Collectors;

public class QuizService {

    public static List<Question> getQuestions(String category) {
        List<Question> all = new ArrayList<>();

        all.add(new Question("What is Java?",
                new String[]{"OS","Language","Browser","DB"}, 1, "JAVA"));

        all.add(new Question("Which keyword is used to inherit?",
                new String[]{"this","super","extends","new"}, 2, "JAVA"));

        all.add(new Question("Which collection does not allow duplicates?",
                new String[]{"List","Set","Map","Array"}, 1, "JAVA"));

        all.add(new Question("What is Python?",
                new String[]{"Snake","Language","Browser","Game"}, 1, "PYTHON"));

        List<Question> filtered = all.stream()
                .filter(q -> q.getCategory().equals(category))
                .collect(Collectors.toList());

        Collections.shuffle(filtered);
        return filtered;
    }
}
