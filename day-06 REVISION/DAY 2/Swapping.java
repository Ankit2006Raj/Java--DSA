import java.util.Scanner;

class Swapping {
    public static void main(String[] args) {
        int temp;
        Scanner ob = new Scanner(System.in);

        System.out.print("enter the first number : ");
        int a = ob.nextInt();

        System.out.print("enter the second number : ");
        int b = ob.nextInt();

        temp = a;
        a = b;
        b = temp;

        System.out.println("after swap first no = " + a);
        System.out.println("after swap second no = " + b);

        ob.close();
    }
}
