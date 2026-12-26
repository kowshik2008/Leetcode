class Solution {
    public int smallestNumber(int n) {
      int i=0;
      int h=0;
      while(i<=n){
        h=(int)Math.pow(2,i);
        if(h>n)
        return h-1;
        else i++;
      }  
      return 0;
    }
}