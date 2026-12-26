class Solution {
    public boolean validDigit(int n, int x) {
      String s="";
      String v="";
      s+=n;
      v+=x;
      if(s.startsWith(v)) 
      return false;
      if(s.contains(v))
      return true;
      return false; 
    }
}