class Solution {
    public boolean increasingTriplet(int[] nums) {
        int low=Integer.MAX_VALUE, seclow=Integer.MAX_VALUE;
        for(int i=0;i<nums.length;i++){
            if(nums[i]<=low){
                low=nums[i];
            }
            
            else if(nums[i]<=seclow){
                seclow=nums[i];
            }
            
            else{
                return true;
            }
        }
        return false;
    }
}