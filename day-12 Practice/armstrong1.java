import java.util.Scanner;

class armstrong1 {
    public static void main(String[] args) {
        Scanner ob = new Scanner(System.in);

        System.out.println("Enter a number");
        int a = ob.nextInt();

        int s = 0;
        int t = a;

        while (a > 0) {
            int r = a % 10;
            s = s + r * r * r;
            a = a / 10;
        }

        if (s == t) {
            System.out.println("number is armstrong");
        } else {
            System.out.println("number is not armstrong");
        }

        ob.close();
    }
}
