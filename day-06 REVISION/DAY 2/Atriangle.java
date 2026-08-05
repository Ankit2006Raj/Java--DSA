import java.util.Scanner;

class Atriangle {
    public static void main(String[] args) {
        Scanner ob = new Scanner(System.in);

        System.out.print("enter the base of triangle:= ");
        double base = ob.nextDouble();

        System.out.print("enter the height of triangle:= ");
        double height = ob.nextDouble();

        double area = (base * height) / 2;
        System.out.println("Area of triangle is : " + area);

        ob.close();
    }
}
