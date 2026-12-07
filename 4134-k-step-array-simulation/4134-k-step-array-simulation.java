class Solution {
    public int[] simulateArray(int[] nums, int k) {
        int n=nums.length;
        int[] arr=nums.clone();
        for(int j=0;j<k;j++){
            nums=arr.clone();
      for(int i=0;i<n;i++){
        if(i>0 && nums[i]>nums[i-1])
        arr[i]+=1;
        if(i<n-1 && nums[i]<=nums[i+1])
        arr[i]-=1;
      }
      } 
      return arr; 
    }
}