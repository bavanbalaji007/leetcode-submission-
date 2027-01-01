class Solution {
    public int maxCount(int[] banned, int n, int maxSum) {
        HashSet<Integer> set=new HashSet<>();
        for(int k:banned){
            if(!set.contains(k)){
                set.add(k);
            }
        }
        int ans=0;
        int sum=0;
        for(int i=1;i<=n;i++){
            if(sum+i>maxSum) break;
            if(set.contains(i)) continue;
            sum+=i;
            ans++;
        }
        return ans;
    }
}