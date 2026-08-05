import java.util.Scanner;

public class Celcius {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the value of farenhiet :- ");
        float farenhiet=sc.nextFloat();

        float Celcius = (farenhiet-32)*5/9;
        System.out.println("The Celcius is  : " + Celcius);
    }
}
