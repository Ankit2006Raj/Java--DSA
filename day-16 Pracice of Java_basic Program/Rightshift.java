import java.util.Scanner;
public class Rightshift {
    public static void main(String[] args) {
        Scanner sc= new Scanner (System.in);
        System.out.println("welcome to the left shift operator ");
        System.out.println("please enter your number : ");
        int num = sc.nextInt();
        int result = num >> 2;

        System.out.print("the right  shift of  " +num+ " is  : " +result);

    }
}
