class Solution {
    public boolean checkIfPangram(String sentence) {
      if(sentence.length()<26)
      return false;
      else{
        for(int i=97;i<123;i++){
            if(sentence.contains((String.valueOf((char)i))))
            continue;
            else return false;
        }
      }
      return true;  
    }
}