import java.util.*;

public class parameter {
    public static void printHelloWorld() {
        System.out.println("Hello World");
    }

    public static void calculatesum() {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        int sum = a + b;
        System.out.println("sum is :" + sum);
    }
    
    public static void main(String[] args) {
        calculatesum();
        printHelloWorld();
    }
}