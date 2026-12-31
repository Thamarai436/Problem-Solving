class Solution {
    public void freq(int[] freq , String s)
    {
        for(int i= 0 ; i < s.length() ; i++)
        {
            char ch = s.charAt(i);
            freq[ch-'0']++;
        }
    }
    public String getHint(String secret, String guess) {
        int cow = 0 , bull = 0;
        int n = secret.length();
        int[] f1 = new int[10];
        int[] f2 = new int[10];
        freq(f1 , secret);
        freq(f2 , guess);
        for(int i = 0 ; i < n ; i++)
        {
            char ch1 , ch2;
            ch1 = secret.charAt(i);
            ch2 = guess.charAt(i);
            if(ch2==ch1){
                bull++;
            f1[ch2-'0']--;
            f2[ch2-'0']--;
            }
        }
        for(int i = 0 ; i < n ; i++){
            char ch2 = guess.charAt(i);
            if(secret.charAt(i) != ch2){
            if(f1[ch2-'0'] > 0){
                cow++;
            }
            else{
                continue;
            }
            f1[ch2-'0']--;
            f2[ch2-'0']--;
            }
        }
        return String.valueOf(bull) + "A" + String.valueOf(cow) + "B";
    }
}