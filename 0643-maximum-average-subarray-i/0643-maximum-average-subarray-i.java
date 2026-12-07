class Solution {
    public double findMaxAverage(int[] nums, int k) {
        int l=0, r=k-1;
        double sum=0, avg=0, maxavg=Double.NEGATIVE_INFINITY;
        if(k==1){
            for(int i=0;i<nums.length;i++){
                maxavg=Math.max(maxavg,nums[i]);
            }
            return maxavg;
        }
        if(nums.length<=k || k==1 && nums.length>k){
            for(int i=0;i<nums.length;i++){
                sum+=nums[i];
            }
            return sum/k;
        }
        for(int i=0;i<k;i++){
            sum+=nums[i];
        }
        avg=sum/k;
        maxavg=avg;
        while(r<nums.length-1){
            sum-=nums[l];
            l++;
            r++;
            sum+=nums[r];
            avg=sum/k;
            maxavg=Math.max(avg,maxavg);
        }
        return maxavg;
    }
}