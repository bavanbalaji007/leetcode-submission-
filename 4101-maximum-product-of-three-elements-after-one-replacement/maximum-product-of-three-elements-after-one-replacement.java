class Solution {
    public long maxProduct(int[] nums) {
        int max1=0,max2=0;
        for(int n:nums){
            n=Math.abs(n);
            if(max1<n){
                max2=max1;
                max1=n;
            }else if(n>=max2) max2=n;
        }
        return (long) max1*max2*100000L;
    }
}