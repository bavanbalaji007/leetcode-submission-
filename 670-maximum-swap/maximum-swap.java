class Solution {
    public int maximumSwap(int num) {
        ArrayList<Integer> arr=new ArrayList<>();
        int temp=num;
        while(temp>0){
            arr.add(temp%10);
            temp/=10;
        }
        Collections.reverse(arr);
        ArrayList<Integer> sorted=new ArrayList<>(arr);
        Collections.sort(sorted, Collections.reverseOrder());
        for(int i=0;i<arr.size();i++){
        if(!arr.get(i).equals(sorted.get(i))){
        for(int j=arr.size()-1;j>i;j--){
            if(arr.get(j).equals(sorted.get(i))){
                Collections.swap(arr,i,j);
                break;
            }
        }
        break;
    }
}
int ans=0;
for(int digit : arr){
    ans=ans*10+digit;
}
return ans;
        
    }
}