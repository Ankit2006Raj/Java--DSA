import java.util.Scanner;

public class SimpleIntrest {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the value of principal :- ");
        double p=sc.nextDouble();
        System.out.println("enter the value of rate :- ");
        double r=sc.nextDouble();
        System.out.println("enter the value of time :- ");
        double t=sc.nextDouble();
        double s=(p*r*t)/100;
        System.out.println("The simple intrest is  " + s);
    }
}
