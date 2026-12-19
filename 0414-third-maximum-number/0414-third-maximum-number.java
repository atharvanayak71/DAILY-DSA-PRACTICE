class Solution {
    public int thirdMax(int[] nums) {
        Arrays.sort(nums);
        int n = nums.length;
        int firstMax = nums[n-1];
        boolean exists = false;
        if(nums.length<3){
            return firstMax;
        }
        int secondMax = Integer.MIN_VALUE;
        for(int i=0;i<nums.length;i++){
            if(nums[i]>secondMax && nums[i]<firstMax){
                secondMax = nums[i];
            }
        }
        int thirdMax = Integer.MIN_VALUE;
        for(int i=0;i<nums.length;i++){
            if(nums[i]>=thirdMax && nums[i]<secondMax){
                thirdMax = nums[i];
                exists = true;
            }
        }
        return exists ? thirdMax : firstMax;
    }
}