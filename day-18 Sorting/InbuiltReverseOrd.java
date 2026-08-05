import java.util.Arrays;
import java.util.Collections; 

public class InbuiltReverseOrd {
    public static void printArr(Integer arr[]) {
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        Integer arr[] = {5, 4, 1, 3, 2};
        
        // This single line replaces all your selection/bubble sort loops
        Arrays.sort(arr,Collections.reverseOrder()); 
        
        printArr(arr); // Outputs: 5 4 3 2 1
    }
}