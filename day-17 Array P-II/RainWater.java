public class RainWater {

    public static int trappedRainWater(int height[]) { // Fixed: int height[]
        int n = height.length;
        
        // 1. Calculate left max boundary - array
        int leftMax[] = new int[n];
        leftMax[0] = height[0];
        for (int i = 1; i < n; i++) { // Fixed: replaced comma with semicolon
            leftMax[i] = Math.max(height[i], leftMax[i - 1]);
        }

        // 2. Calculate right max boundary - array
        int rightMax[] = new int[n];
        rightMax[n - 1] = height[n - 1];
        for (int i = n - 2; i >= 0; i--) { // Fixed: replaced comma with semicolon
            // Fixed: changed rightMax[i-1] to rightMax[i+1]
            rightMax[i] = Math.max(height[i], rightMax[i + 1]); 
        }

        int trappedWater = 0;

        // 3. Loop to calculate water levels
        for (int i = 0; i < n; i++) {
            // water level = min(leftmax boundary, rightmax boundary)
            int waterLevel = Math.min(leftMax[i], rightMax[i]);
            
            // trapped water = water level - height[i]
            trappedWater += waterLevel - height[i];
        }

        return trappedWater;
    }

    public static void main(String[] args) {
        int height[] = {4, 2, 0, 6, 3, 2, 5};
        
        // Printing the output directly to match the lecture final output
        System.out.println(trappedRainWater(height));
    }
}