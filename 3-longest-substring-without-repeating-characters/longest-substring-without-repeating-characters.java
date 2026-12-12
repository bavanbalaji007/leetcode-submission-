class Solution {
    public int lengthOfLongestSubstring(String s) {
        boolean[] freq=new boolean[65536];
        int max=0;
        int i=0,j=0;
        while(i<s.length() && j<s.length()){
            char ch=s.charAt(j);
            
                while(freq[ch] && i<s.length()){
                    char c=s.charAt(i);
                    freq[c]=false;
                    i++;
                }
            
            max=Math.max(max,j-i+1);
            freq[ch]=true;
            j++;

        }
        return max;
    }
}