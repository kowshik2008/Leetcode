class Solution {
    public int[] numberGame(int[] nums) {
    Arrays.sort(nums);
    int t=0;
    // if(nums.length<3){
    //     t=nums[0];

    // }
    for(int i=0;i<nums.length-1;i+=2){
        t=nums[i];
        nums[i]=nums[i+1];
        nums[i+1]=t;        
    }
    return nums;
    }
}