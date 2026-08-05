import java.util.Scanner;

class Sintrest {
    public static void main(String[] args) {
        Scanner ob = new Scanner(System.in);

        System.out.print("enter the value of principal:= ");
        double p = ob.nextDouble();

        System.out.print("enter the value of rate:= ");
        double r = ob.nextDouble();

        System.out.print("enter the value of time:= ");
        double t = ob.nextDouble();

        double si = (p * r * t) / 100;
        System.out.print("simple interest is : " + si);

        ob.close();
    }
}
