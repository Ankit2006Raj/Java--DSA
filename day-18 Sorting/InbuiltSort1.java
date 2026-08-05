import java.util.Arrays;

public class InbuiltSort1 {
    public static void printArr(int arr[]) {
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        int arr[] = {5, 4, 1, 3, 2};
        
        // Sorts only from index 0 to index 2 (stops before index 3)
        // It will only sort the numbers: 5, 4, 1
        Arrays.sort(arr, 0, 3); 
        
        printArr(arr); // Outputs: 1 4 5 3 2  (Notice 3 and 2 stayed untouched!)
    }
}