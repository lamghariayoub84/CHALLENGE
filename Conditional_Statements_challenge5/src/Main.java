import java.lang.invoke.SwitchPoint;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        System.out.println("Enter the caractere :");
        String saisie = input.nextLine().trim();
        if(saisie.isEmpty()){
            System.out.println("you did not enter any character");
        }
        else {
            char caractere = Character.toUpperCase(saisie.charAt(0));
            switch (caractere) {
                case 'A':
                case 'E':
                case 'I':
                case 'O':
                case 'U':
                    System.out.println("character is a vowel");
                    break;
                case 'B':
                case 'C':
                case 'D':
                case 'F':
                case 'G':
                case 'H':
                case 'J':
                case 'K':
                case 'L':
                case 'M':
                case 'N':
                case 'P':
                case 'Q':
                case 'R':
                case 'S':
                case 'T':
                case 'V':
                case 'W':
                case 'X':
                case 'Y':
                case 'Z':
                    System.out.println("Character is a consonant");
                    break;
                default:
                    System.out.println("not a letter");
            }
            input.close();
        }


    }
}