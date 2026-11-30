package quiz_protectora;

public class Main {
    public static void main(String[] args) {
        QuizEngine quizEngine = new QuizEngine();

        do {
            quizEngine.playGame();
        } while (quizEngine.askPlayAgain());

        System.out.println("----------------------------------------------------------------------------------------");
        quizEngine.showStatistics();
    }
}