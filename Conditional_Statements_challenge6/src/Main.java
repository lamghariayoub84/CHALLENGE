import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner input =new Scanner(System.in);
        try {
            System.out.println("Please enter your weight (kg): ");
            String weightinput = input.nextLine().trim();
            if (weightinput.isEmpty()) {
                System.out.println("Error: weight cannot be empty!");
                return;
            }
            double weight = Double.parseDouble(weightinput);

            System.out.println("Please enter your height: ");
            String heightinput = input.nextLine().trim();
            if (heightinput.isEmpty()) {
                System.out.println("Error: height cannot be empty!");
                return;
            }

            double height = Double.parseDouble(heightinput);
            double BMI=(weight/(height*height));
            if (BMI<18.5){
                System.out.println("you are underweight");
            }
            else if (BMI>=18.5 && BMI<=24.9){
                System.out.println("you are normal weight");
            }
            else if (BMI>=25 && BMI<=29.9){
                System.out.println("you are overweight");
            }
            else
            {
                System.out.println("you are Obese");
            }
        }
        catch (NumberFormatException e) {
            System.out.println("Error: Please enter valid numeric values (use a dot or comma).");
        }
        finally {
           input.close();
        }

    }
}