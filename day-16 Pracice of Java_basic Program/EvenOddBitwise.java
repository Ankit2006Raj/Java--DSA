import java.util.Scanner;

public class EvenOddBitwise {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a number");
        System.out.print("welcome to the even / odd calculator using bitwise operator ");
        int n=sc.nextInt();

        if((n&1) ==1){
            System.out.println("The number is odd");
        }else{
            System.out.println("The number is even");
        }
    }
}
