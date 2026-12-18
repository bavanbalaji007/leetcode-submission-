class Solution {
    public String capitalizeTitle(String title) {
       String[] arr=title.split("\\s+");
       StringBuilder sb=new StringBuilder();
       for(String str:arr){
        str=str.toLowerCase();
        if(str.length()<=2)sb.append(str);
        else {
            str=str.substring(0,1).toUpperCase()+str.substring(1);
            sb.append(str);
        }
        sb.append(' ');
       }
       return sb.toString().trim();
    }
}