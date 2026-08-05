import java.util.Arrays; // Don't forget to import this!

public class InbuiltSort {
    public static void printArr(int arr[]) {
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        int arr[] = {5, 4, 1, 3, 2};
        
        // This single line replaces all your selection/bubble sort loops
        Arrays.sort(arr); 
        
        printArr(arr); // Outputs: 1 2 3 4 5
    }
}