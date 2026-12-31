class Solution {
    public int findCenter(int[][] edges) {
        HashMap<Integer,Integer> map=new HashMap<>();
        int ans=0;
        int cnt=0;
        for(int[] arr:edges){
            for(int i=0;i<arr.length;i++){
                map.put(arr[i],map.getOrDefault(arr[i],0)+1);
                int v=map.get(arr[i]);
                if(v>cnt){
                    cnt=v;
                    ans=arr[i];
                }
            }
        }
        return ans;
    }
}