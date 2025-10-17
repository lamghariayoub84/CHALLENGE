import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
//challenge 2
        Scanner inputscore = new Scanner(System.in);
        System.out.println("Enter your score");
        int score = inputscore.nextInt();
        if (score >= 90 && score <= 100) {
            System.out.println("your grade is A");
        } else if (score >= 80 && score <= 89) {
            System.out.println("your grade is B");
        } else if (score >= 70 && score <= 79) {
            System.out.println("your grade is C");
        } else if (score >= 60 && score <= 69) {
            System.out.println("your grade is D");
        } else if (score == 0 && score <= 59) {
            System.out.println("your grade is F");
        }
    }
}