import java.util.Scanner;

public class ParameterDemo1{
    public static void findMax(int a, int b){
        if(a>b){
            System.out.println(a+ " is greater");

        }
        else if(b>a)
        {
            System.out.println(b+" is greater");
        }
        else{
            System.out.println("Both are equal");
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the first number:- ");
        int a = sc.nextInt();
        System.out.println("Enter the second number:- ");
        int b = sc.nextInt();
        findMax(a,b);
    }
}