class Solution {
    public int secondHighest(String s) {
        int max=-1;
        int sec=-1;
        for(char ch:s.toCharArray()){
            if(!Character.isLetter(ch)){
                int n=ch-'0';
                if(max<n){
                    sec=max;
                    max=n;
                }else if(max>n && sec<n) sec=n;
            }
        }
        return sec;
    }
}