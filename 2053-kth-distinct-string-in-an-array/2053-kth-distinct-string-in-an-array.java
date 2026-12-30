class Solution {
    public String kthDistinct(String[] arr, int k) {
     int y=0;
     int o=0;
     for(int i=0;i<arr.length;i++){
        y=0;
        for(int j=0;j<arr.length;j++){
            if(arr[i].equals(arr[j]))
            y++;
        }
        if(y==1)
        o++;
        if(o==k)
        return arr[i];
     }   
     return "";
    }
}