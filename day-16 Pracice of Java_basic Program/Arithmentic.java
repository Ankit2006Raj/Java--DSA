import java.util.Scanner;
public class Arithmentic {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number a :");
        int a = sc.nextInt();
        System.out.println("Enter a number b :");
        int b = sc.nextInt();
        int Sum=a+b;
        int Sub=a-b;
        int Mul=a*b;
        int Div=a/b;
        int Mod=a%b;
        System.out.println("Sum="+Sum);
        System.out.println("Sub="+Sub);
        System.out.println("Mul="+Mul);
        System.out.println("Div="+Div);
        System.out.println("Mod="+Mod);

    }
}
