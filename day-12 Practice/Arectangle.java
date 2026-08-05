import java.util.Scanner;

class Arectangle {
    public static void main(String[] args) {

        Scanner ob = new Scanner(System.in);

        System.out.print("Enter the length of rectangle: ");
        double length = ob.nextDouble();

        System.out.print("Enter the breadth of rectangle: ");
        double breadth = ob.nextDouble();

        double area = length * breadth;

        System.out.println("Area of rectangle is: " + area);

        ob.close();
    }
}
