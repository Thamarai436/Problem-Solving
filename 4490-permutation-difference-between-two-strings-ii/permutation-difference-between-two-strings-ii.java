class Solution {
    public void makefreq(ArrayList<ArrayList<ArrayList<Integer>>> freq1 , String s) {
        ArrayList<ArrayList<Integer>> alp = new ArrayList<>();
        for(int i = 0 ; i < 26 ; i ++)
        {
            alp.add(new ArrayList());
        }
        freq1.add(new ArrayList(alp));
        for(int i = 0 ; i < s.length() ; i++)
        {
            char ch = s.charAt(i);
            int index = ch - 'a';
            freq1.get(0).get(index).add(i);
        }
    }
    public long findPermutationDifference(String s, String t) {
        ArrayList<ArrayList<ArrayList<Integer>>> freq1 = new ArrayList<>(26);
        ArrayList<ArrayList<ArrayList<Integer>>> freq2 = new ArrayList<>(26);
        makefreq(freq1 , s);
        makefreq(freq2, t);
        long cost = 0;
        for(int i = 0 ; i < 26; i++)
        {
            for(int j = 0 ; j < freq1.get(0).get(i).size() ; j++)
            {
                int a1 = freq1.get(0).get(i).get(j);
                int a2 = freq2.get(0).get(i).get(j);
                cost+=(int)Math.abs(a1-a2);
            }
        }
        return cost;
    }
}