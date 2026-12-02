class Solution {
    public String sortSentence(String s) {
        String[] arr=s.split(" ");
        String[] e=new String[arr.length];
        int c=0;
        int y=1;
        while(c<arr.length){
        for(int i=0;i<arr.length;i++){
            if(y==arr[i].charAt(arr[i].length()-1)-'0'){
            StringBuffer sb=new StringBuffer(arr[i]);
            sb.deleteCharAt(arr[i].length()-1);
            y++;
           e[c]=sb.toString();
           c++;
           break;
        }
            }
        }
        return String.join(" ",e);
    }
}