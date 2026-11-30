class Solution {
    public int trap(int[] height) {
        int[] maxLeft = new int[height.length];
        int[] maxRight = new int[height.length];
        int total = 0;

        maxLeft[0] = 0; maxRight[height.length - 1] = 0;

        for (int i = 1; i < height.length; i++) {
            maxLeft[i] = Math.max(maxLeft[i - 1], height[i - 1]);
        }

        for (int i = height.length - 2; i >= 0; i--) {
            maxRight[i] = Math.max(maxRight[i + 1], height[i + 1]);
        }

        for (int i = 0; i < height.length; i++) {
            int diff = Math.min(maxLeft[i], maxRight[i]) - height[i];

            if (diff > 0)
                total += diff; 
        }

        return total;        
    }
}
