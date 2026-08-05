public class LargestElement {

    public static void main(String[] args) {

        int[][] arr = {
                {2, 8, 5},
                {10, 3, 6},
                {7, 1, 9}
        };

        // Assume first element is largest
        int largest = arr[0][0];

        // Check every element
        for (int i = 0; i < arr.length; i++) {

            for (int j = 0; j < arr[0].length; j++) {

                if (arr[i][j] > largest) {
                    largest = arr[i][j];
                }

            }
        }

        System.out.println("Largest Element = " + largest);
    }
}