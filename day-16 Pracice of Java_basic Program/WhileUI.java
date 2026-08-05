import java.util.Scanner;

public class WhileUI {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number: ");
        int num = sc.nextInt();
        int i=1;
        while (i<=num){
            System.out.println(i);
            i++;
        }
    }
}
