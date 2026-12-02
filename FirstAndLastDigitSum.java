import java.util.Scanner;

/*
 * Lab 2 - Task 4
 * Calculating sum of first and last digit with a custom function.
 */
public class Lab2Task4 {

    // Helper method to extract and sum digits
    public static int getFirstAndLastSum(int num) {
        num = Math.abs(num); // handle negatives like -145

        int lastDigit = num % 10;

        // Keep dividing until single digit left
        int firstDigit = num;
        while (firstDigit >= 10) {
            firstDigit /= 10;
        }

        return firstDigit + lastDigit;
    }

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.print("Enter a number (>= 2 digits): ");
        int number = scan.nextInt();

        if (Math.abs(number) < 10) {
            System.out.println("Invalid input: number must have at least 2 digits.");
        } else {
            int result = getFirstAndLastSum(number);
            System.out.println("Result: " + result);
        }

        scan.close();
    }
}