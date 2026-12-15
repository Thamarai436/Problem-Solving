class Solution {
    public int function(int[] arr , int index ,int sum)
    {
        if(index == arr.length) return sum;
        if(index%2 == 0) return function(arr, index+1, sum+arr[index]);
        return function(arr,index+1,sum-arr[index]);
    }
    public int alternatingSum(int[] nums) {
        int res = function(nums,0,0);
        return res;
    }
}