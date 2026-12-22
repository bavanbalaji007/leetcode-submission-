class Solution {
    public int minDeletion(String s, int k) {
        int[] arr=new int[26];
        int sum=0;
        for(char ch:s.toCharArray()){
            arr[ch-'a']++;
        }
        Arrays.sort(arr);
        for(int i=25-k;i>=0;i--){
            sum+=arr[i];
        }
        return sum;
    }
}