import java.util.Scanner;

class triangle {
    public static void main(String args[]) {
        Scanner ob = new Scanner(System.in);
        System.out.print("Enter the base: ");
        double b = ob.nextDouble();
        System.out.print("Enter the height: ");
        double h = ob.nextDouble();
        double area = (b * h) / 2;
        System.out.println("Area of the triangle is: " + area);
        ob.close();
    }
}
