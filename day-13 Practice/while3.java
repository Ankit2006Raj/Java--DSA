import java.util.Scanner;

class While3 {
    public static void main(String[] args) {
        Scanner ob = new Scanner(System.in);

        System.out.print("Enter the number : ");
        int a = ob.nextInt();

        int i = 1;
        while (i <= 10) {
            System.out.println(a + "*" + i + "=" + (a * i));
            i++;
        }

        ob.close();
    }
}
