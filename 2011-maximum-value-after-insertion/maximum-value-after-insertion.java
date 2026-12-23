class Solution {
    public String maxValue(String n, int x) {
        boolean neg=n.charAt(0)=='-';
        int start=neg?1:0;
        for(int i=start;i<n.length();i++){
            int curr=n.charAt(i)-'0';
            if((!neg && curr<x)||(neg && curr>x)){
                return n.substring(0,i)+x+n.substring(i);
            }
        }
        return n+x;
    }
}