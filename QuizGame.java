import java.util.Scanner;

public class QuizGame {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Questions and answers
        String[] questions = {
            "1) Which planet is known as the Red Planet?\n a) Earth\n b) Mars\n c) Jupiter\n d) Venus",
            "2) Who invented Java Programming?\n a) James Gosling\n b) Dennis Ritchie\n c) Bjarne Stroustrup\n d) Guido van Rossum",
            "3) Which is the largest ocean on Earth?\n a) Atlantic Ocean\n b) Indian Ocean\n c) Arctic Ocean\n d) Pacific Ocean"
        };

        char[] answers = {'b', 'a', 'd'}; // correct answers
        char[] userAnswers = new char[questions.length];

        int score = 0;

        System.out.println("=== Welcome to the Quiz Game ===");
        System.out.println("Type a, b, c, or d as your answer.\n");

        // Loop through questions
        for (int i = 0; i < questions.length; i++) {
            System.out.println(questions[i]);
            System.out.print("Your answer: ");
            userAnswers[i] = sc.next().toLowerCase().charAt(0);

            if (userAnswers[i] == answers[i]) {
                System.out.println("✅ Correct!\n");
                score++;
            } else {
                System.out.println("❌ Wrong! Correct answer is: " + answers[i] + "\n");
            }
        }

        // Final score
        System.out.println("=== Quiz Finished ===");
        System.out.println("You scored " + score + " out of " + questions.length);

        // Fun feedback
        if (score == questions.length) {
            System.out.println("🎉 Excellent! You're a genius!");
        } else if (score >= 2) {
            System.out.println("👍 Good job! Keep practicing.");
        } else {
            System.out.println("😢 Better luck next time!");
        }

        sc.close();
    }
}
