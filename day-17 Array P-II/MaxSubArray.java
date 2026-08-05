public class MaxSubArray {
    public static void maxSubarraySum(int numbers[]) {
        int currSum = 0;
        int maxSum = Integer.MIN_VALUE;

        for (int i = 0; i < numbers.length; i++) {
            int start = i;
            for (int j = i; j < numbers.length; j++) {
                int end = j;
                currSum = 0;
                
                // Calculate the sum of the current subarray
                for (int k = start; k <= end; k++) {
                    currSum += numbers[k];
                }
                
                // Update maxSum if the current subarray sum is larger
                if (maxSum < currSum) {
                    maxSum = currSum;
                }
            }
        }
        
        System.out.println("Max Subarray Sum = " + maxSum);
    }

    public static void main(String[] args) {
        //int numbers[] = { 2, 4, 6, 8, 10 };
        int numbers[] = { 1, -2, 6, -1, 3};
        maxSubarraySum(numbers);
    }
    
}

