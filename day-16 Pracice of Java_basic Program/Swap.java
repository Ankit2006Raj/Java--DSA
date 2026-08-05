import java.util.Scanner;
public class Swap {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number a :");
        int a = sc.nextInt();
        System.out.println("Enter a number b :");
        int b = sc.nextInt();
        int temp=a;
        a=b;
        b=temp;
        System.out.println("Enter a number a:"+a);
        System.out.println("Enter a number b:"+b);
    }
}
