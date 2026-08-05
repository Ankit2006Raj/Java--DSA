import java.util.Scanner;
class swapping{
public static void main(String args[]){
Scanner ob=new Scanner(System.in);
System.out.print("Enter first number :");
int a=ob.nextInt();
System.out.print("Enter second number :");
int b=ob.nextInt();
a=a+b;
b=a-b;
a=a-b;
System.out.println("a ="+a);
System.out.println("b ="+b);
}
}