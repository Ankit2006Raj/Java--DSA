import java.util.Scanner;

class Acircle {
    public static void main(String[] args) {
        Scanner ob = new Scanner(System.in);

        System.out.print("enter the radius ");
        float r = ob.nextFloat();
        double pi = 3.14;
        double area = pi * r * r;
        System.out.print("area=" + area);

        ob.close();
    }
}
