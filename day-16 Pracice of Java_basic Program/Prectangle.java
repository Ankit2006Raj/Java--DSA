import java.util.Scanner;
public class Prectangle {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the side of the rectangle :- ");
        float side=sc.nextFloat();

        System.out.println("enter the height of the rectangle :- ");
        float height=sc.nextFloat();

        float Perimeter=2*(side+height);
        System.out.println("the perimeter of the rectangle is "+Perimeter);
    }
}
