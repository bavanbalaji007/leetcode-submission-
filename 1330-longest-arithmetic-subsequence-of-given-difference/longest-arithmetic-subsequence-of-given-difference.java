class Solution {
    public int longestSubsequence(int[] arr, int d) {
        HashMap<Integer,Integer> map=new HashMap<>();
        int max=0;
        for(int curr:arr){
            int prev=curr-d;
            int len=map.getOrDefault(prev,0)+1;
            max=Math.max(max,len);
            map.put(curr,len);
        }
        return max;
    }
}