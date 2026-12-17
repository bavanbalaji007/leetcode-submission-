class Solution {
    public List<Integer> numOfBurgers(int t, int c) {
        List<Integer> ans=new ArrayList<>();
        if(t%2!=0) return ans;
        int x=(t-2*c)/2;
        int y=(c-x);
        if(x<0 ||y<0) return ans;
        ans.add(x);
        ans.add(y);
        return ans;
    }
}