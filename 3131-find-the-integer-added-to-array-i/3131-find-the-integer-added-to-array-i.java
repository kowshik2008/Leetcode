class Solution {
    public int addedInteger(int[] nums1, int[] nums2) {
    //  int sum1=0;
    //  int sum2=0;
    //  for(int i=0;i<nums1.length;i++){
    //     sum1+=nums1[i];
    //     sum2+=nums2[i];
    //  }   
    //  int u=sum2-sum1;
    Arrays.sort(nums1);
    Arrays.sort(nums2);
    return nums2[0]-nums1[0];
    }
}