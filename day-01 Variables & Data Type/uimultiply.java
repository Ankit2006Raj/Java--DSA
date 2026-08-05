import java.util.Scanner;
public class uimultiply {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("the value of a is: ");
        int a = sc.nextInt();
        System.out.print("the value of b is: ");
        int b = sc.nextInt();

        int product = a * b;
        System.out.println("The product of " + a + " and " + b + " is: " + product);
    }
}
