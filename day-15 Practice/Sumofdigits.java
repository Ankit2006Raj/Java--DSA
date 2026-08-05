//sum of digits using for loop
import java.util.Scanner;
public class Sumofdigits {
    public static void main(String[]args){
        Scanner ob= new Scanner(System.in);
        System.out.print("Enter any number :");
        int a=ob.nextInt();
        int s=0;
        while(a>0)
        {
            int r = a % 10;
            s = s + r;
            System.out.println(s);
            a = a / 10;
        }
        System.out.println("Sum of digits = "+s);
    }
}


