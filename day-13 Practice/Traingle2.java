import java.util.Scanner;
public class Traingle2{
    public static void main(String[] args){
        Scanner ob=new Scanner(System.in);
        System.out.println("Enter base");
        double b=ob.nextInt();
        System.out.println("Enter Height");
        double h=ob.nextInt();
        double Area=(b*h/2);
        System.out.println("Area of traingle = "+ Area);

    }

}
