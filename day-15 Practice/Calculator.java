import java.util.Scanner;

class Calculator {
    public static void main(String[] args) {
        Scanner ob = new Scanner(System.in);

        System.out.print("Enter the value of a: ");
        int a = ob.nextInt();

        System.out.print("Enter the value of b: ");
        int b = ob.nextInt();

        System.out.print("Enter the operator (+, -, *, /): ");
        char c = ob.next().charAt(0);

        switch (c) {
            case '+':
                System.out.println("Sum = " + (a + b));
                break;
            case '-':
                System.out.println("Subtraction = " + (a - b));
                break;
            case '*':
                System.out.println("Multiplication = " + (a * b));
                break;
            case '/':
                if (b != 0) {
                    System.out.println("Division = " + (a / b));
                } else {
                    System.out.println("Error: Division by zero");
                }
                break;
            default:
                System.out.println("Sorry, wrong choice");
        }

        ob.close();
    }
}
