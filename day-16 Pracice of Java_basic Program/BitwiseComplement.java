import java.util.Scanner;

public class BitwiseComplement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Welcome to the the show case of Bitwise Compliment");
        System.out.println("Please enter your number");
        int num = sc.nextInt();
        int result = ~num;
        System.out.println("the Bitwise complement of " + num + " is :-" + result);

    }
}
