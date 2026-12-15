class Solution {
    public int minimumDistance(int[] nums) {
        int min=1000;
        int r=0;
        boolean f=false;
        if(nums.length>2){       
      for(int i=0;i<nums.length;i++){
        for(int j=i+1;j<nums.length;j++){
            for(int k=j+1;k<nums.length;k++){
                if(nums[i]==nums[j] && nums[j]==nums[k]){
                    r+=Math.abs(i-j)+Math.abs(j-k)+Math.abs(k-i);
                    f=true;
                    if(min>r)
                    min=r;
                    r=0;
                }
            }
            }
        }
      }if(f==true)
      return min; 
      return -1;
    }
}