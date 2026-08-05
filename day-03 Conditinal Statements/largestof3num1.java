import java.util.*;
public class largestof3num1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the value of A");
        int a = sc.nextInt();
        System.out.println("Enter the value of B");
        int b = sc.nextInt();
        System.out.println("Enter the value of C");
        int c = sc.nextInt();
                if(a>=b && a>=c){
            System.out.println("a is largest");
        }
        else if(b>=a && b>=c){
            System.out.println("b is largest");
        }
        else{
            System.out.println("c is largest");
        }
    }
}