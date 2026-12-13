class Solution {
    public int maxProductDifference(int[] nums) {
       Arrays.sort(nums);
       int y=nums.length-1;
       return nums[y]*nums[y-1]-nums[0]*nums[1]; 
    }
}