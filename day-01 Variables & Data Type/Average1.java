import java.util.Scanner;

public class Average1 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("First number: ");
        int first = sc.nextInt();

        System.out.print("Second number: ");
        int second = sc.nextInt();

        System.out.print("Third number: ");
        int third = sc.nextInt();

        float average = (first + second + third) / 3.0f; //float average = (float)(first + second + third) / 3;

        System.out.println("Average = " + average);
    }
}