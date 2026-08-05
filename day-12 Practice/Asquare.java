import java.util.Scanner;

class ASquare {
    public static void main(String[] args) {
        Scanner ob = new Scanner(System.in);

        System.out.print("Enter the side of square: ");
        double side = ob.nextDouble();

        double area = side * side;
        System.out.println("Area of square is: " + area);

        ob.close();
    }
}
