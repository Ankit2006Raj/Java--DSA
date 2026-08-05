import java.util.Scanner;

class Cintrest {
    public static void main(String[] args) {
        Scanner ob = new Scanner(System.in);

        System.out.println("enter the value of principal");
        double p = ob.nextDouble();

        System.out.println("enter the value of rate");
        double r = ob.nextDouble();

        System.out.println("enter the value of time");
        double t = ob.nextDouble();

        double ci = p * Math.pow((1 + r / 100), t);
        System.out.println("compound interest is : " + ci);

        ob.close();
    }
}
