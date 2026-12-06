class Solution {
    public int[] simulateArray(int[] nums, int k) {
        for(int step = 0; step<k; step++){
        int [] updated = new int[nums.length];
        for(int i=0; i<nums.length; i++){
            updated[i] = nums[i];
        }
        for(int i=0; i<updated.length; i++){
            if(i>0 && nums[i]>nums[i-1]){
                updated[i]++;
            }
            if(i<nums.length-1 && nums[i] <= nums[i+1]){
                updated[i]--;
            }
        }
        nums = updated;
        }
        return nums;
    }
}