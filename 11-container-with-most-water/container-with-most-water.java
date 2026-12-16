class Solution {
    public int maxArea(int[] height) {
        int maxAmount = 0;
        int start = 0, end = height.length - 1;
        while (start <= end) {
            int h = Math.min(height[start], height[end]);
            int width = end - start;
            int amount = width * h;
            maxAmount = Math.max(maxAmount, amount);
            if (height[end] > height[start])
                start++;
            else if (height[start] >= height[end])
                end--;
        }
        return maxAmount;
    }
}