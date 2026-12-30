class Solution {
    public void nextPermutation(int[] nums) {
        int n = nums.length;
        int pivot = -1;
        for(int i = n - 2 ; i>=0 ; i--){
            if(nums[i] < nums[i+1]){
                pivot = i;
                break;
            }
        }
        if(pivot!=-1){
            int swap_index = -1;
            for(int i = n - 1 ; i >= 0 ; i--){
                if(nums[pivot] < nums[i]){
                  swap_index = i;
                  break;
                }
            }
            int temp = nums[pivot];
            nums[pivot] = nums[swap_index];
            nums[swap_index] = temp;
        }
        int start = pivot + 1;
        int end = n - 1;
        if(end-pivot > 1){
        while(start <= end){
            int temp = nums[start];
            nums[start] = nums[end];
            nums[end] = temp;
            start++;
            end--;
        }
        }
    }
}