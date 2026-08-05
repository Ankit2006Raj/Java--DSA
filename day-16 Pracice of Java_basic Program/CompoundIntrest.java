import java.util.Scanner;

public class CompoundIntrest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the value of principal :- ");
        double p=sc.nextDouble();
        System.out.println("enter the value of rate :- ");
        double r=sc.nextDouble();
        System.out.println("enter the value of time :- ");
        double t=sc.nextDouble();
        double CI= p* Math.pow((1+r/100),t);
        System.out.println("The CI is Rs : " + CI);
;
    }
}
