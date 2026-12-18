class Solution {
    public int[] sortArray(int[] nums) {
        return mergeSort(nums);
    }
    static int[] mergeSort(int[] arr){
        if(arr.length == 1){
            return arr;
        }
        int mid = arr.length/2;
        int[] left = mergeSort(Arrays.copyOfRange(arr,0,mid));
        int[] right = mergeSort(Arrays.copyOfRange(arr , mid,arr.length));

        return merge(left,right);
    }
    static int[] merge(int[] left , int[] right){
        int[] merge = new int[left.length + right.length];

        int left_index = 0;
        int right_index = 0;
        int k = 0;

        while(left_index < left.length && right_index < right.length)
        {
            if(left[left_index] > right[right_index])
            {
                merge[k++] = right[right_index];
                right_index++;
            }
            else{
                merge[k++] = left[left_index];
                left_index++;
            }
        }
        while(left_index < left.length){
            merge[k++] = left[left_index++];
        }
        while(right_index < right.length)
        {
            merge[k++]=right[right_index++];
        }
        return merge;
    }
}
