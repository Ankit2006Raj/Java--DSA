import java.util.Scanner;

class Arectangle {
    public static void main(String[] args) {
        Scanner ob = new Scanner(System.in);

        System.out.print("enter the length of rectangle:= ");
        double length = ob.nextDouble();

        System.out.print("enter the breadth of rectangle:= ");
        double breadth = ob.nextDouble();

        double area = length * breadth;
        System.out.print("Area of rectangle is : " + area);

        ob.close();
    }
}
