import java.util.Scanner;

public class Relatinalava {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Welcome to DL portal ");
        System.out.println("Enter the your age ");
        int age=sc.nextInt();
        if(age>=18) {
            System.out.println("You are eligible for driving");
        }else{
            System.out.println("You are not eligible for driving");

        }
    }
}
