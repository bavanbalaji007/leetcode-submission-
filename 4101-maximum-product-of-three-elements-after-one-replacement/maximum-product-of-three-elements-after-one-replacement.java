class Solution {
    public long maxProduct(int[] nums) {
        int max1=nums[0],max2=Integer.MIN_VALUE;
        for(int i=1;i<nums.length;i++){
            int n=nums[i];
            if(Math.abs(n)>Math.abs(max1)){
                max2=max1;
                max1=n;
            }else if(max2==Integer.MIN_VALUE||(Math.abs(n)>Math.abs(max2) && Math.abs(max1)>=Math.abs(n))) max2=n;
        }
        long ans=0;
        max1=Math.abs(max1);
        max2=Math.abs(max2);
        ans=((long)max1)*((long)max2)*100_000L;
        return ans;
    }
}