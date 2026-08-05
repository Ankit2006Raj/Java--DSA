import java.util.Scanner;
class swap{
public static void main(String args[])
{
int temp;
Scanner ob=new Scanner(System.in);
System.out.print("enter the first number");
int a=ob.nextInt();
System.out.print("enter the second number");
int b=ob.nextInt();
temp=a;
a=b;
b=temp;
System.out.println("num1 is"+a);
System.out.println("num2 is"+b);
}
}