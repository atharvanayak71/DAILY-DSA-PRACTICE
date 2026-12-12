class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        int MaxLen = Integer.MIN_VALUE;
        int i = 0;
        int j = 0;
        while(j<nums.length){
            if(nums[j] == 1){
                j++;
            }
            else{
                MaxLen = Math.max(MaxLen, j-i);
                j++;
                i=j;
            }
        }
        MaxLen = Math.max(MaxLen, j-i);
        return MaxLen;
    }
}