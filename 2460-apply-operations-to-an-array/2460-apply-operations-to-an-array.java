class Solution {
    public int[] applyOperations(int[] nums) {
        int[] arr=new int[nums.length];
        int l=0;
       for(int i=0;i<nums.length-1;i++){
        if(nums[i]==nums[i+1]){
            nums[i]*=2;
            nums[i+1]=0;
        }
       } 
       for(int i=0;i<nums.length;i++){
        if(nums[i]!=0){
            arr[l]=nums[i];
            l++;
        }
       }
    //    int l=0;
    //    int r=nums.length-1;
    //    while(l<r){
    //     if(nums[l]==0){

    //     }
    //    }
    return arr;
    }
}