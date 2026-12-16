class Solution {
    public List<String> printVertically(String s) {
        String[] sarr=s.split(" ");
        int max=0;
        for(int i=0;i<sarr.length;i++) max=Math.max(max,sarr[i].length());
        List<StringBuilder> arr=new ArrayList<>();
        for(int i=0;i<max;i++) arr.add(new StringBuilder());
        for(String str :sarr){
            for(int i=0;i<max;i++){
               if(i<str.length()){
                 arr.get(i).append(str.charAt(i));
               }else{
                arr.get(i).append(' ');
               }
            }
        }
        List<String> ans=new ArrayList<>();
        for(int i=0;i<max;i++) ans.add(arr.get(i).toString().stripTrailing());
        return ans;
    }
}