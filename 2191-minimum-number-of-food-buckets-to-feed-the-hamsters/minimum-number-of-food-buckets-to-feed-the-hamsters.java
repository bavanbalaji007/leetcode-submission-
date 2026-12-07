class Solution {
    public int minimumBuckets(String hamsters) {
        if(hamsters.length()==1) return (hamsters.charAt(0)=='.')?0:-1;
        int n=hamsters.length();
        if((hamsters.charAt(0)=='H'&& hamsters.charAt(1)=='H')||(hamsters.charAt(n-1)=='H'&&hamsters.charAt(n-2)=='H')) return -1;
        int i=0;
        int cnt=0;
        while(i<n){
            if(hamsters.charAt(i)=='H'){
                if(i+2<n && hamsters.charAt(i)=='H' && hamsters.charAt(i+1)=='.'){
                    i+=3;
                    cnt++;
                    continue;
                }else if((i-1>=0 && hamsters.charAt(i-1)=='.')||(i+1<n && hamsters.charAt(i+1)=='.')) {cnt++;
                }else return -1;
            }
            i++;
        }
        return cnt;
    }
}