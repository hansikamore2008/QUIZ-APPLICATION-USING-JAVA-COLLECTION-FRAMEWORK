
import java.util.*;

class Question {
    String question;
    String[] options;
    int answer;

    Question(String q, String[] o, int a) {
        question = q;
        options = o;
        answer = a;
    }
}

public class QuizApp {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<Question> quiz = new ArrayList<>();

        quiz.add(new Question(
            "Which language is used for Android?",
            new String[]{"C", "Java", "Python", "HTML"}, 2));

        quiz.add(new Question(
            "Which is not a Java keyword?",
            new String[]{"class", "static", "main", "int"},
            3));

        quiz.add(new Question(
            "Which collection allows duplicates?",
            new String[]{"Set", "List", "Map", "None"},
            2));

        quiz.add(new Question(
            "Which method starts a thread?",
            new String[]{"run()", "start()", "begin()", "execute()"},
            2));

        quiz.add(new Question(
            "Which stores key-value pairs?",
            new String[]{"ArrayList", "HashSet", "HashMap", "Stack"},
            3));

        Collections.shuffle(quiz);

        int score = 0;

        System.out.println("===== JAVA QUIZ APPLICATION =====");

        for (int i = 0; i < quiz.size(); i++) {

            Question q = quiz.get(i);

            System.out.println("\n" + (i + 1) + ". " + q.question);

            for (int j = 0; j < 4; j++) {
                System.out.println((j + 1) + ". " + q.options[j]);
            }

            System.out.print("Enter your answer: ");
            int choice = sc.nextInt();

            if (choice == q.answer) {
                System.out.println("Correct Answer!");
                score++;
            } else {
                System.out.println("Wrong Answer!");
            }
        }

        System.out.println("\n===== QUIZ RESULT =====");
        System.out.println("Total Questions: " + quiz.size());
        System.out.println("Correct Answers: " + score);
        System.out.println("Wrong Answers: " + (quiz.size() - score));
        System.out.println("Final Score: " + score + "/" + quiz.size());

        sc.close();
    }
}
