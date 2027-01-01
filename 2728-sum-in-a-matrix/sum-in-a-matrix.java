class Solution {
    public int matrixSum(int[][] nums) {
        int n=nums.length;
        int m=nums[0].length;
        for(int[] arr:nums){
            Arrays.sort(arr);
            int i=0,j=m-1;
            while(i<j){
                int temp=arr[i];
                arr[i]=arr[j];
                arr[j]=temp;
                i++;
                j--;
            }
        }
        int ans=0;
        for(int i=0;i<m;i++){
            int max=0;
            for(int j=0;j<n;j++){
                max=Math.max(nums[j][i],max);
            }
            ans+=max;
        }
        return ans;
        
    }
}