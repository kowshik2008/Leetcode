class Solution {
    public String truncateSentence(String s, int k) {
       String[] arr=s.split(" ");
       String n="";
       for(int i=0;i<k;i++){
        if(i!=k-1)
        n+=arr[i]+" ";
        else
        n+=arr[i];
       } 
       return n;
    }
}