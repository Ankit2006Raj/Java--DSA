import java.util.Scanner;

public class bitwiseAnd {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter First number");
        int First=sc.nextInt();
        System.out.println("Enter Second number");
        int Second=sc.nextInt();

        int result =First & Second;
        System.out.println("Result is "+result);
    }
}
