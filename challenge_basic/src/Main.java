import java.sql.SQLOutput;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //challenge 1
        int age =25;
        String firstName="Ayoub";
        String lastName="lamghari";
        double PI=3.14;
        int radios=5;
        String favoriteSuperhere="BATMAN";
        String favoriteQuote ="3ich w mathdich";
        //challenge 1
        int num1=10;
        int num2=5;
        int resultat=0;
        String  operator = "";
        switch (operator){
            case "+" :
                resultat=num1+num2;
            break ;
            case "-":
                resultat=num1-num2;
                break;
            case "*":
                resultat=num1*num2;
                break;
            case "/":
                resultat=num1/num1;
                break;

        }
        System.out.println("Age :"+age);
    }
}