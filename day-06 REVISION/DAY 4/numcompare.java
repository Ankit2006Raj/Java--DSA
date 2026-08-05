import java.util.Scanner;

class numcompare {
    public static void main(String[] args) {
        Scanner ob = new Scanner(System.in);

        System.out.println("enter first number  :");
        int a = ob.nextInt();

        System.out.println("enter second number  :");
        int b = ob.nextInt();

        if (a > b) {
            System.out.println("num " + a + " is greater than " + b + ".");
        } else {
            System.out.println("num " + b + " is greater than " + a + ".");
        }

        ob.close();
    }
}
