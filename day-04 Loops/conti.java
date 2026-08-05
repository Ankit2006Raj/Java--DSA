import java.util.*;
public class conti {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n;
        do {
            System.out.print("Enter a positive number: ");
            n = sc.nextInt();
            if (n % 10 == 0) {
                continue;
            }
            System.out.println("You entered: " + n);

        } while (true);
    }
}