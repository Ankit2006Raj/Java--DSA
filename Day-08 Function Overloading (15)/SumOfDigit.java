import java.util.*;

public class SumOfDigit {

    public static int sumOfDigits(int n) {

        int sum = 0;

        while (n != 0) {
            int digit = n % 10;
            sum = sum + digit;
            n = n / 10;
        }

        return sum;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter an integer: ");
        int number = sc.nextInt();

        int result = sumOfDigits(number);

        System.out.println("Sum of digits = " + result);
    }
}