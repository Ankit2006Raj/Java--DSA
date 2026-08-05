import java.util.Scanner;

class switchcal{
    public static void main(String[] args) {
        Scanner ob = new Scanner(System.in);

        System.out.print("Enter the value of a : ");
        int a = ob.nextInt();

        System.out.print("Enter the value of b : ");
        int b = ob.nextInt();

        ob.nextLine(); // consume leftover newline

        System.out.print("Enter the operator : ");
        String operator = ob.nextLine();

        switch (operator) {
            case "+":
                System.out.println("Sum=" + (a + b));
                break;
            case "-":
                System.out.println("Sub=" + (a - b));
                break;
            case "*":
                System.out.println("Multi=" + (a * b));
                break;
            case "/":
                System.out.println("Div=" + (a / b));
                break;
            default:
                System.out.println("Sorry wrong choice");
        }

        ob.close();
    }
}
