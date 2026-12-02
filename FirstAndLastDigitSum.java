import java.util.Scanner;


public class FirstAndLastDigitSum {

    
    public static int getFirstAndLastSum(int num) {
        num = Math.abs(num); 

        int lastDigit = num % 10;

       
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
