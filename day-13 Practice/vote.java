import java.util.Scanner;

class vote {
    public static void main(String[] args) {
        Scanner ob = new Scanner(System.in);

        System.out.print("Enter the age := ");
        int age = ob.nextInt();

        if (age < 18) {
            System.out.println("Person cannot vote");
            System.out.println("Person can vote after " + (18 - age) + " year(s).");
        } else {
            System.out.println("Person can vote");
        }

        ob.close();
    }
}
