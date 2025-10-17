import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Scanner input=new Scanner(System.in);

        System.out.println("Enter the current hour (0-23)");

        int hour=input.nextInt();

      if(hour>=5 && hour<=11){
          System.out.println("Good morning");
      }
      else if(hour>=12 && hour<=17){
          System.out.println("Good afternoon");
      }
      else if(hour>=18 && hour<=23){
          System.out.println("Good evening");
      }
      else {
          System.out.println("Good night");
      }

    }
}