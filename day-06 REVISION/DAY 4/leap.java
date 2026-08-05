import java.util.Scanner;

class leap {
    public static void main(String[] args) {
        Scanner ob = new Scanner(System.in);

        System.out.println("enter the year :");
        int year = ob.nextInt();

        if (year % 4 == 0) {
            System.out.println("leap year");
        } else {
            int y = 4 - (year % 4);
            System.out.println("next leap year after " + y + " year");
        }

        ob.close();
    }
}
