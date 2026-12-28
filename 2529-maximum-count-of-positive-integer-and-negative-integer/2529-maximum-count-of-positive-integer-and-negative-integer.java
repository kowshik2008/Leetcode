class Solution {
    public int maximumCount(int[] nums) {
        int i=0;
        int p=0;
        for(int j=0;j<nums.length;j++){
            if(nums[j]>0)
            p++;
            if(nums[j]<0)
            i++;
        }
        // int n=0;
        // int j=nums.length-1;
        // while(i<j){
        //     int mid=(i+j)/2;
        //     if(nums[mid]>0){
        //     i=mid+1;
        //     if(nums[mid]>0)
        //     p=nums.length-mid;
        //     }
        //     if(nums[mid]<0){
        //     j=mid-1;
        //     if(nums[mid]<0)
        //     n=mid;

        //     }
        // }
        if(p>i)
        return p;
        return i;
    }
}