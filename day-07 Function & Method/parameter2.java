import java.util.*;

public class parameter2{
    public static void printHelloWorld() {
        System.out.println("Hello World");
    }

    public static int calculatesum(int a, int b) {  //parameter or formal parameter
        
        int sum = a + b;
        return sum;
    }
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        int sum = calculatesum(a, b);   //argument or actual parameter
        System.out.println("sum is :" + sum);
    }
}