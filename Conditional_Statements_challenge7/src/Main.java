import java.time.Month;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
            Scanner input = new Scanner(System.in);
            try {
                System.out.println("Enter a number (1-12)");
                String month = input.nextLine().trim();
                if (month.isEmpty()) {
                    System.out.println("Error:enter a month");
                }
                int monthint = Integer.parseInt(month);
                if (monthint < 1 || monthint > 12) {
                    System.out.println("Error:is month invalid");
                }
                switch (monthint) {
                    case 1:
                        System.out.println("January :31 journey");
                        break;
                    case 2:
                        System.out.println("February :28 journey");
                        break;
                    case 3:
                        System.out.println("March :31 journey");
                        break;
                    case 4:
                        System.out.println("April :30 journey");
                        break;
                    case 5:
                        System.out.println("May :31 journey");
                        break;
                    case 6:
                        System.out.println("June :30 journey");
                        break;
                    case 7:
                        System.out.println("July :31 journey");
                        break;
                    case 8:
                        System.out.println("August :31 journey");
                        break;
                    case 9:
                        System.out.println("September :30 journey");
                        break;
                    case 10:
                        System.out.println("October :31 journey");
                        break;
                    case 11:
                        System.out.println("November :30 journey");
                        break;
                    case 12:
                        System.out.println("December :31 journey");
                        break;
                    default:
                        System.out.println("enter a month");
                }
            }catch (NumberFormatException e){
                System.out.println("enter a number of month");
            }finally {
                input.close();
            }



    }
}