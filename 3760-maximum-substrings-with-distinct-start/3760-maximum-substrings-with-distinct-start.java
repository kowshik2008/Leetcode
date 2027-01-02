class Solution {
    public int maxDistinct(String s) {
    //   int c=0;
    //   int f=0;
    //   for(int i=0;i<s.length();i++){
    //     f=0;
    //     // for(int j=0;j<s.length();j++){
    //         if(s.charAt(i)==s.charAt(j))
    //         f++;
    //         if(f>1)
    //         break;
    //     // }
    //     // if(f==1)
    //     c++;
    //   }  
    HashSet<Character> d=new HashSet<>();
    for(int i=0;i<s.length();i++){
        d.add(s.charAt(i));
    }
      return d.size();
    }
}