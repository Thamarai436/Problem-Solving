class Solution {
    public String freq(String s)
    {
        int count = 1;
        String ret= "";
        if(s.length() == 1) count = 1;
        char curr =  s.charAt(0);
        for(int i = 1 ; i < s.length() ; i++)
        {
            char ch = s.charAt(i);
            if(ch == curr){
                count++;
            }
            else{
                ret += String.valueOf(count) + String.valueOf(curr);
                count = 1;
                curr = ch;
            }
        }
        return ret+= String.valueOf(count) + String.valueOf(curr);
    }
    public String recursive(int n)
    {
        if(n==1) return "1";
        String word;
        return word = new String(freq(recursive(n-1))); 
    }
    public String countAndSay(int n) {
        return recursive(n);
    }
}