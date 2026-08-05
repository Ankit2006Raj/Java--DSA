import java.util.Scanner;

class positive {
    public static void main(String[] args) {
        Scanner ob = new Scanner(System.in);

        System.out.print("enter any number  : ");
        int a = ob.nextInt();

        if (a > 0) {
            System.out.println(a + " is positive number.");
        } else {
            System.out.println(a + " is negative number.");
        }

        ob.close();
    }
}
