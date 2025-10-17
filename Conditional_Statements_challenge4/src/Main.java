import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
Scanner input=new Scanner(System.in);
        System.out.println("Enter number");
        int n=input.nextInt();
        if(n<0)
        {
            System.out.println("the number is negative");
        }
        else if(n==0)
            {
            System.out.println("is a neutral number");
            }
        else if(n>0)
        {
            System.out.println("he number is positive");
        }
    }
}