class Solution {
    public boolean checkInclusion(String s1, String s2) {
        int[] freq=new int[26];
        for(char ch:s1.toCharArray()) freq[ch-'a']++;
       int[] freq2=new int[26];
       int win=s1.length(),len=s2.length();
       int left=0,right=0;
       while(left<len && right<len){
        int currsize=right-left+1;
        freq2[s2.charAt(right)-'a']++;
       if(currsize==win){
            int f=0;
            for(int i=0;i<26;i++){
                if(freq[i]!=freq2[i]){
                    f=1;
                    break;
                }
            }
            if(f==0) return true;
            freq2[s2.charAt(left)-'a']--;
            left++;
        }
        right++;
       }
        return false;
    }
}