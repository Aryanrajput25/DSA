class Solution {
    public boolean uniqueOccurrences(int[] arr) {
        HashMap<Integer,Integer> map=new HashMap<>();
        for(int i=0;i<arr.length;i++){
            map.put(arr[i],map.getOrDefault(arr[i],0)+1);
        }
        int[] nums=new int[map.size()];
        int i=0;
        for(int num: map.values()){
            nums[i]=num;
            i++;
        }
        Arrays.sort(nums);
        for(int j=1;j<nums.length;j++){
            if(nums[j]==nums[j-1]) return false;
        }
        return true;
    }
}