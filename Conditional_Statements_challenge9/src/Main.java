import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        try {
            System.out.print("Please enter your age: ");
            String ageStr = input.nextLine().trim();
            if (!ageStr.matches("\\d+")) {
                System.out.println("Please enter a valid number for age.");
                return;
            }

            int age = Integer.parseInt(ageStr);
            int price;

            if (age <= 12) {
                price = 5;
            } else if (age >= 13 && age <= 17) {
                price = 8;
            } else {
                String studentId;
                while (true) {
                    System.out.print("Do you have a student ID (yes or no): ");
                    studentId = input.nextLine().trim().toLowerCase();

                    if (studentId.equals("yes") || studentId.equals("no")) {
                        break;
                    } else {
                        System.out.println("Invalid input. Please enter only 'yes' or 'no'.");
                    }
                }

                if (studentId.equals("yes")) {
                    price = 10;
                } else {
                    price = 15;
                }
            }

            System.out.println("The ticket price for a movie: $" + price);

        } finally {
            input.close();
        }
    }
}
