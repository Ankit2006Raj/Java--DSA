import java.util.Scanner;
public class square{
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.print("enter the number :- ");
        int number = sc.nextInt();
        int square = number * number;
        System.out.println("the square of the number is :- " +square);
    }
}