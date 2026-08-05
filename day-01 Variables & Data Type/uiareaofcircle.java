import java.util.*;

public class uiareaofcircle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the radius of the circle: ");
        float radius = sc.nextFloat();
        Double area = 3.14 * radius * radius;
        System.out.println("The area of the circle with radius " + radius + " is: " + area);
    }
}
