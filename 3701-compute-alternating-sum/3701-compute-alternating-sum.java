class Solution {
    public int alternatingSum(int[] nums) {
    int sum=0;
    int n=nums.length;
    if(n<2)
    return nums[0];
    for(int i=0;i<n-1;i+=2){
        sum+=nums[i]-nums[i+1];        
    }
    if(n%2!=0)
    sum+=nums[n-1]; 
    return sum;   
    }
}