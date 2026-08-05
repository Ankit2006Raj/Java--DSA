import java.util.Scanner;

public class CalculateGrade {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Welcome to Grade Calculator");
        System.out.print("Enter your % percentage: ");
        int percentage = sc.nextInt();

        if(percentage >=905){
            System.out.println("Your grade is A");
        } else if (percentage>=75) {
            System.out.println("Your grade is B");
        }else if (percentage>=50) {
            System.out.println("Your grade is C");
        }else if (percentage>=40) {
            System.out.println("Your grade is D");
        }else{
            System.out.println("Your grade is F");
        }
    }
}
