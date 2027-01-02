class Solution {
    public int secondHighest(String s) {
        int[] f = new int[10];
        ArrayList<Integer> num = new ArrayList<>();
        for(char ch : s.toCharArray()){
            if(ch>='0'&&ch<='9'){
                f[ch-'0']++;
            }
        }
        for(int i = 0 ; i < 10 ; i++)
        {
            if(f[i] > 0) num.add(i);
        }
        Collections.sort(num , Collections.reverseOrder());
        // System.out.print(num);
        return num.size() > 1 ? num.get(1) : -1;
    }
}