package quiz_protectora;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Scanner;

public class QuizEngine {
    private QuestionBank questionBank;
    private Scanner sc;
    private ArrayList<GameRecord> gameRecords;
    private static final int MIN_QUESTIONS = 5;
    private static final int MAX_QUESTIONS = 20;
    private static final int BONUS_POINTS = 100;
    private static final int REQUIRED_STREAK = 3;
    private static final int REQUIRED_ERRORS = 3;
    private static final String MESSAGE_LOW = "Debes esforzarte un poco mas!!";
    private static final String MESSAGE_MEDIUM = "Has respondido correctamente pocas preguntas, pero puedes mejorar!!";
    private static final String MESSAGE_HIGH = "Has respondido gran parte de las preguntas correctamente, vas por buen camino!!";
    private static final String MESSAGE_PERFECT = "Has respondido todas las preguntas correctamente, sigue asi!!";

    public QuizEngine() {
        this.questionBank = new QuestionBank();
        this.sc = new Scanner(System.in);
        this.gameRecords = new ArrayList<>();
    }

    public String askUsername() {
        while (true) {
            String username;
            System.out.println("Introduzca su nombre de usuario");
            username = sc.nextLine();

            if(!username.trim().isEmpty()) {
                return username;
            }

            System.out.println("Nombre de usuario no valido, debe contener al menos un caracter!");
        }
    }

    public String askCategory() {
        while (true) {
            String[] categories = questionBank.getCategories();
            String categoryOption;
            System.out.println("Seleccione una de las categorias");
            System.out.println("1) " + categories[0] + "\n2) " + categories[1]);
            categoryOption = sc.nextLine();

            if(categoryOption.equals("1")) {
                return categories[0];
            } else if (categoryOption.equals("2")) {
                return categories[1];
            }

            System.out.println("La categoria ingresada es incorrecta, porfavor escriba 1 o 2");
        }
    }

    public int askNumQuestions() {
        while (true) {
            int numQuestions = 0;
            System.out.println("Introduzca la cantidad de preguntas que desea responder (minimo 5 preguntas, como maximo 20 preguntas)");

            if(sc.hasNextInt()) {
                numQuestions = sc.nextInt();
                sc.nextLine();
            } else {
                sc.nextLine();
            }

            if (numQuestions >= MIN_QUESTIONS && numQuestions <= MAX_QUESTIONS) {
                return numQuestions;
            }

            System.out.println("Cantidad ingresada erroneamente");
        }
    }

    public char askValidAnswer() {
        while (true) {
            String answer;
            System.out.println("Ingrese su respuesta");
            answer = sc.nextLine();
            answer = answer.trim().toLowerCase();
            if (answer.equals("a") || answer.equals("b") || answer.equals("c")) {
                return answer.charAt(0);
            }

            System.out.println("Respuesta invalida, responda solo con las siguientes opciones validas 'a', 'b' o 'c'");
        }
    }

    public double calculatePercentage(int correctAnswers, int totalQuestions) {
        return ((double) correctAnswers / totalQuestions) * 100;
    }

    public String buildFinalMessage(double percentage) {
        if (percentage >= 100) {
            return MESSAGE_PERFECT;
        } else if (percentage >= 67) {
            return MESSAGE_HIGH;
        } else if (percentage >= 34) {
            return MESSAGE_MEDIUM;
        } else {
            return MESSAGE_LOW;
        }
    }

    public void playGame() {
        String username;
        String category;
        int numQuestions;
        char userAnswer;

        username = askUsername();
        System.out.println("----------------------------------------------------------------------------------------");
        category = askCategory();
        System.out.println("----------------------------------------------------------------------------------------");
        numQuestions = askNumQuestions();
        System.out.println("----------------------------------------------------------------------------------------");

        ArrayList<Question> selectedQuestions = questionBank.getRandomQuestions(category, numQuestions);

        int correctAnswers = 0;
        int incorrectAnswers = 0;
        int consecutiveErrors = 0;
        int streak = 0;
        int bonus = 0;

        int questionIndex = 0;

        while (questionIndex < selectedQuestions.size() && consecutiveErrors < REQUIRED_ERRORS) {
            System.out.println("Pregunta " + (questionIndex + 1) + " de " + selectedQuestions.size());
            System.out.println(selectedQuestions.get(questionIndex).showFormattedQuestion());
            userAnswer = askValidAnswer();

            if (selectedQuestions.get(questionIndex).isCorrectAnswer(userAnswer)) {
                System.out.println("Respuesta correcta");
                correctAnswers++;
                consecutiveErrors = 0;
                streak++;

                if (streak >= REQUIRED_STREAK) {
                    bonus += BONUS_POINTS;
                    System.out.println("Tienes una racha activa de " + streak + " con un bonus de " + bonus);
                }
            } else {
                System.out.println("Respuesta incorrecta");
                incorrectAnswers++;
                consecutiveErrors++;
                streak = 0;
            }

            System.out.println("----------------------------------------------------------------------------------------");

            questionIndex ++;
        }

        double percentage = calculatePercentage(correctAnswers, selectedQuestions.size());

        if (consecutiveErrors == REQUIRED_ERRORS) {
            System.out.println("GAME OVER\nTres errores seguidos");
        } else {
            System.out.println("JUEGO TERMINADO");
        }

        System.out.println(buildFinalMessage(percentage));
        System.out.println("Porcentaje de aciertos: " + String.format("%.2f", percentage) + "%");
        System.out.println("Correctas: " + correctAnswers + " | Incorrectas: " + incorrectAnswers + " | Bonus: " + bonus);

        gameRecords.add(new GameRecord(username, LocalDateTime.now(), correctAnswers, incorrectAnswers, bonus));
    }

    public boolean askPlayAgain() {
        while (true) {
            String againOption;
            System.out.println("1. Jugar de nuevo\n2. Salir");
            againOption = sc.nextLine();

            if(againOption.equals("1")) {
                return true;
            } else if (againOption.equals("2")) {
                return false;
            }

            System.out.println("La opcion ingresada es incorrecta, porfavor escriba 1 o 2");
        }
    }

    public void showStatistics() {
        if (!gameRecords.isEmpty()) {
            for(int i = 0; i < gameRecords.size(); i++) {
                System.out.println(gameRecords.get(i).getFormattedRecord());
            }
        } else {
            System.out.println("No hay partidas guardadas!");
        }
    }
}
