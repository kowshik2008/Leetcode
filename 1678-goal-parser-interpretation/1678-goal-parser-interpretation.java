class Solution {
    public String interpret(String command) {
      String s="";
      for(int i=0;i<command.length();i++){
        if(command.charAt(i)=='G')
        s+=command.charAt(i);
        else if(command.charAt(i)=='(' && command.charAt(i+1)==')')
        s+="o";
        else if(command.charAt(i)=='(' && command.charAt(i+1)=='a') s+="al";
      }
      return s;
    }
}