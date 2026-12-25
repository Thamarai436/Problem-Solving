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
                if(count!=1){
                ret +=  String.valueOf(curr) + String.valueOf(count) ;}
                else{
                    ret += String.valueOf(curr);
                }
                count = 1;
                curr = ch;
            }
        }
        return count !=1 ? ret + String.valueOf(curr) + String.valueOf(count) : ret+String.valueOf(curr) ;
    }
    public int compress(char[] chars) {
        String res = freq(new String(chars));
        int k = 0;
        for(char c : res.toCharArray()){
            chars[k++] = c;
        }
        return k;
    }
}