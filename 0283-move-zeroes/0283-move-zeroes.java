class Solution {
    public void moveZeroes(int[] nums) {
        int y=-1;
        for(int i=0;i<nums.length;i++){
            if(nums[i]==0){
                y=i;
                break;
            }
        }
        if(y==-1) return;
        for(int x=y+1;x<nums.length;x++){
            if(nums[x]!=0){
                swap(nums,x,y);
                y++;
            }
        }
    }
    void swap(int[] nums, int x, int y){
        int temp=nums[x];
        nums[x]=nums[y];
        nums[y]=temp;
    }
}