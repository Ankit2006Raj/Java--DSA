import java.util.Scanner;

class sumdigit {
    public static void main(String[] args) {
        Scanner ob = new Scanner(System.in);

        System.out.print("Enter any number : ");
        int a = ob.nextInt();

        int s = 0;
        while (a > 0) {
            int r = a % 10;
            s = s + r;
            a = a / 10;
        }

        System.out.println("Sum of digits : " + s);
        ob.close();
    }
}
