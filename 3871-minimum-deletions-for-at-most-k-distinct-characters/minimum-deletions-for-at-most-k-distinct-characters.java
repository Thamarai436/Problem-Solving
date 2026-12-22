class Solution {
    public int minDeletion(String s, int k) {
        int[] f = new int[26];
        int count = 0, cnt = 0;
        for (int i = 0; i < s.length(); i++) {
            if (f[s.charAt(i) - 'a'] == 0) {
                count++;
            }
            f[s.charAt(i) - 'a']+=1;
        }
        while(count>k)
        {
            int min = Integer.MAX_VALUE;
            int min_index = 0;
            for(int i = 0 ; i < 26 ; i++)
            {
                if(f[i] > 0) {
                    if(min > f[i])
                    {
                        min = f[i];
                        min_index = i;
                    }
                }
                // System.out.println(min_index);
            }
            f[min_index] = 0;
            cnt+=min;
            count--;
            
        }
        // System.out.println(Arrays.toString(f));
        return cnt;
    }
}