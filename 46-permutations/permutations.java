class Solution {
    public void nextPermutation(List<Integer> nums, List<Integer> temp) {
    int n = nums.size();
    int pivot = -1;for(
    Integer num:nums)
    {
        temp.add(num);
    }for(
    int i = n - 2;i>=0;i--)
    {
        if (temp.get(i) < temp.get(i + 1)) {
            pivot = i;
            break;
        }
    }if(pivot!=-1)
    {
        int swap_index = -1;
        for (int i = n - 1; i >= 0; i--) {
            if (temp.get(pivot) < temp.get(i)) {
                swap_index = i;
                break;
            }
        }
        int tmp = temp.get(pivot);
        temp.set(pivot, temp.get(swap_index));
        temp.set(swap_index, tmp);
    }
    int start = pivot + 1;
    int end = n - 1;if(end-pivot>1)
    {
        while (start < end) {
            int swapTmp = temp.get(start);
            temp.set(start, temp.get(end));
            temp.set(end, swapTmp);
            start++;
            end--;
        }
    }
}

    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> res = new ArrayList<>();
        int fact = 1;
        int n = nums.length;
        for(int i = 1; i <= n ; i++){
            fact = fact * i;
        }
        List<Integer> list = new ArrayList<>();
        for(int i = 0 ; i < n ; i++){
        list.add(nums[i]);
        }
        res.add(list);
        for(int i = 0 ; i < fact - 1 ; i++)
        {
          List<Integer>temp = new ArrayList<>();
          nextPermutation(res.get(i) , temp);
          res.add(temp);
        }
        return res;
    }
}