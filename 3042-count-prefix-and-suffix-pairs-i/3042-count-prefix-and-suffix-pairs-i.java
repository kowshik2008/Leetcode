class Solution {
    public int countPrefixSuffixPairs(String[] words) {
        int c=0;
        for(int i=0;i<words.length;i++){
            for(int j=0;j<words.length;j++){
                // if(words[j].contains(words[i]))
                // c++;
               if(i<j){
                if(words[j].startsWith(words[i]) && words[j].endsWith(words[i]))
                c++;
               }
            }
        }
        return c;
    }
}