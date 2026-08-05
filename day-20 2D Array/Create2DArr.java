public class Create2DArr {

    public static void main(String[] args) {

        // Create a 2D array with 2 rows and 3 columns
        int[][] arr = new int[2][3];

        // Store values
        arr[0][0] = 10;
        arr[0][1] = 20;
        arr[0][2] = 30;

        arr[1][0] = 40;
        arr[1][1] = 50;
        arr[1][2] = 60;

        // Print all values
        for (int i = 0; i < arr.length; i++) {

            for (int j = 0; j < arr[0].length; j++) {

                System.out.print(arr[i][j] + " ");

            }

            System.out.println(); // Move to next row
        }
    }
}