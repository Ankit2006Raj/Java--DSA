import java .util.Scanner;
public class UserInput {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter your name:");
        String name=sc.nextLine();
        System.out.println("Good Morning," +name);
        System.out.print(name +",also tell me your age:-");
        int age=sc.nextInt();
        System.out.println(name+"  your age is " +age);
    }
}
