import java.util.Scanner;

public class Create2DArr1 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Create a 2D Array (3 Rows × 3 Columns)
        int[][] arr = new int[3][3];

        // Input and Store Values
        System.out.println("Enter 9 Elements:");

        for (int i = 0; i < arr.length; i++) {

            for (int j = 0; j < arr[0].length; j++) {

                arr[i][j] = sc.nextInt();

            }
        }

        // Print Array
        System.out.println("2D Array:");

        for (int i = 0; i < arr.length; i++) {

            for (int j = 0; j < arr[0].length; j++) {

                System.out.print(arr[i][j] + " ");

            }

            System.out.println();
        }
    }
}