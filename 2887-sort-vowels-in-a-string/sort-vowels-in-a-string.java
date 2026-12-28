class Solution {
    public boolean isV(char ch){
        ch=Character.toLowerCase(ch);
        return ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u';
    }
    public String sortVowels(String s) {
        ArrayList<Character> arr=new ArrayList<>();
        for(char ch:s.toCharArray()){
            if(isV(ch)) arr.add(ch);
        }
        Collections.sort(arr);
        StringBuilder sb=new StringBuilder();
        int i=0;
        for(char ch:s.toCharArray()){
            if(!isV(ch)) sb.append(ch);
            else{
                sb.append(arr.get(i++));
                
            }
        }
        return sb.toString();
    }
}