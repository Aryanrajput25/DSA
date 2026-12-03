class Solution {
    public boolean increasingTriplet(int[] nums) {
        int low=Integer.MAX_VALUE, seclow=Integer.MAX_VALUE;
        for(int i=0;i<nums.length;i++){
            if(nums[i]<low){
                low=nums[i];
            }
            if(nums[i]>low){
                if(nums[i]<seclow){
                    seclow=nums[i];
                }
            }
            if(nums[i]>low && nums[i]>seclow){
                return true;
            }
        }
        return false;
    }
}