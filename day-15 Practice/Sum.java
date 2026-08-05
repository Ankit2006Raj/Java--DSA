import java.util.Scanner;

public class Sum {
    public static void main(String[] args) {
        Scanner ob = new Scanner(System.in);

        System.out.println("Enter First Number");
        int a = ob.nextInt();

        System.out.println("Enter Second Number");
        int b = ob.nextInt();

        int c = a + b;
        int d = a - b;
        int e = a * b;
        int f = a / b;

        System.out.println("add=" + c);
        System.out.println("sub=" + d);
        System.out.println("multiply=" + e);
        System.out.println("divide=" + f);
    }
}
