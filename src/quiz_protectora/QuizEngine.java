package quiz_protectora;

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
    // mensajes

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
}
