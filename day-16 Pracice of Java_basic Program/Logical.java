import java.util.Scanner;

public class Logical {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.println("Welcome to Ticket discount Counter");
        System.out.println("Enter your age ");
        int age=sc.nextInt();
        System.out.println("Are you Female ? (true/false) ");
        boolean isFemale=sc.nextBoolean();

        if(age<5){
            System.out.println("You got 75% discount");
        }else if (isFemale){
            System.out.println("You got 60% discount");
        }else if (age>60 && !isFemale){
            System.out.println("You got 50% discount");
        }else{
            System.out.println("You got no discount");
        }
    }
}
