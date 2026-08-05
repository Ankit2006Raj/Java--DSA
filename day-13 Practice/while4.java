import java.util.Scanner;

class While4 {
    public static void main(String[] args) {
        Scanner ob = new Scanner(System.in);

        System.out.print("Enter any number : ");
        int a = ob.nextInt();

        int i = 2, c = 0;

        while (i < a) {
            if (a % i == 0)
                c++;
            i++;
        }

        if (c == 0 && a > 1) {
            System.out.println("number prime");
        } else {
            System.out.println("number not prime");
        }

        ob.close();
    }
}
