class Solution {
    public int[] decode(int[] encoded, int first) {
        int e=encoded.length;
      int[] arr=new int[e+1];
      arr[0]=first;
      for(int i=0;i<e;i++){
        arr[i+1]=encoded[i]^arr[i];
      } 
      return arr; 
    }
}