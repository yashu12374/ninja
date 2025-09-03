import java.util.Scanner;

public class SumOfDigits {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num = sc.nextInt();
        int sum = 0, digit;

        int temp = num;
        while (temp > 0) {
            digit = temp % 10;   // last digit
            sum += digit;        // add digit to sum
            temp /= 10;          // remove last digit
        }

        System.out.println("Sum of digits of " + num + " = " + sum);
    }
}
