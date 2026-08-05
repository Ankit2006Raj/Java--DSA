import java.util.Scanner;
public class InputOutputArr{
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // 5 boxes ka array banaya
        int[] marks = new int[5];

        // Input lena
        System.out.println("Enter 5 Marks:");

        for(int i = 0; i < marks.length; i++) {

            // Har input ko array me store kar rahe hain
            marks[i] = sc.nextInt();
        }

        // Output print karna
        System.out.println("Your Marks:");

        for(int i = 0; i < marks.length; i++) {

            System.out.println(marks[i]);
        }

    }
}