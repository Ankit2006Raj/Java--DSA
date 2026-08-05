import java.util.Scanner;

class Herons {
    public static void main(String[] args) {
        Scanner ob = new Scanner(System.in);

        System.out.println("enter the value of side a :");
        double a = ob.nextDouble();

        System.out.println("enter the value of side b :");
        double b = ob.nextDouble();

        System.out.println("enter the value of side c :");
        double c = ob.nextDouble();

        double s = (a + b + c) / 2;
        double area = Math.sqrt(s * (s - a) * (s - b) * (s - c));

        System.out.println("area of triangle : " + area);

        ob.close();
    }
}
