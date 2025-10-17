import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
      //challenge 1
        Scanner input=new Scanner(System.in);
        System.out.println("Enter your age :");
        int age=input.nextInt();

        if(age<13)
        {
            System.out.println("you are Child");
        }
        else if(age>=13 && age<=19)
        {
            System.out.println("you are teenage");
        }
        else if(age>=20)
        {
            System.out.println("you are Adult");
        }

    }
}