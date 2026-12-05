class Solution {
    public int findMiddleIndex(int[] nums) {
        int[] prefix=new int[nums.length];
        int[] suffix=new int[nums.length];
        int presum=0, suffsum=0;
        for(int i=0;i<nums.length;i++){
            prefix[i]=presum;
            presum+=nums[i];
        }
        for(int i=nums.length-1;i>=0;i--){
            suffix[i]=suffsum;
            suffsum+=nums[i];
        }
        for(int i=0;i<nums.length;i++){
            if(prefix[i]==suffix[i]) return i;
        }
        return -1;
    }
}