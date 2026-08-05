import java.util.Scanner;

class Table2 {
	public static void main(String args[]) {
		Scanner ob = new Scanner(System.in);
		System.out.print("Enter a number to print its table: ");
		int num = ob.nextInt();

		int i = 1;
		while (i <= 10) {
			System.out.println(num + " x " + i + " = " + (num * i));
			i++;
		}
	}
}
