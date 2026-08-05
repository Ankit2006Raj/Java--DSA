import java.util.Scanner;
public class average{
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.print("first number :- ");
        int first = sc.nextInt();
        System.out.print("second number :- ");
        int second = sc.nextInt();
        System.out.print("third number :- " );
        int third = sc.nextInt();
        int average = (first + second + third) / 3;
        System.out.println("the average of three number is :- " +average);
    }
}