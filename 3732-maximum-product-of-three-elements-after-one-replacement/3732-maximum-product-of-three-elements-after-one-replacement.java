class Solution {
    public long maxProduct(int[] nums) {

        int firstMax = Integer.MIN_VALUE;
        int secondMax = Integer.MIN_VALUE;

        for(int i=0; i<nums.length;i++){
            if(Math.abs(nums[i])>firstMax){
                secondMax = firstMax;
                firstMax = Math.abs(nums[i]);
            }else if(Math.abs(nums[i])>secondMax){
                secondMax = Math.abs(nums[i]);
            }
        }
        return 1L * 100000 * firstMax * secondMax;
    }
}