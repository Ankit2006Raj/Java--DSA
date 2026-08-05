import java.util.Scanner;

class d1_6 {
    public static void main(String[] kvch) {
        Scanner ob = new Scanner(System.in);
        System.out.println("Enter First Number");
        int a = ob.nextInt();
        System.out.println("Enter Second Number");
        int b = ob.nextInt();
        int c = a + b;
        System.out.println(c);
        System.out.println("sum=" + c);
        System.out.println(a + "+" + b + "=" + c);
        ob.close();
    }
}
