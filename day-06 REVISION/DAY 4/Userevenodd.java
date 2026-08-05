import java.util.Scanner;

class Userevenodd {
    public static void main(String[] args) {
        Scanner ob = new Scanner(System.in);

        System.out.print("enter the number := ");
        int a = ob.nextInt();

        if (a % 2 == 0) {
            System.out.println("number even");
        } else {
            System.out.println("number odd");
        }

        ob.close();
    }
}
