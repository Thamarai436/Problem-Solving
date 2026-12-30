class Solution {
    public int trap(int[] height) {
        int left = 0 , right = height.length;
        int left_max = height[left] , right_max = height[right-1];
        int water = 0;
        while(left < right){
            if(left_max < right_max){
                left++;
                left_max = Math.max(left_max,height[left]);
                water += left_max - height[left];
            }else{
                right--;
                right_max = Math.max(right_max,height[right]);
                water += right_max - height[right];
            }
        }
        return water;
    }
}