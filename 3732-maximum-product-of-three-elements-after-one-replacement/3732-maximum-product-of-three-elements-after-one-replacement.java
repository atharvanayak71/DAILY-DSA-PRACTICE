class Solution {
    public long maxProduct(int[] nums) {

        int n = nums.length;
        long max = Long.MIN_VALUE;

        Arrays.sort(nums);

            long a = 1l * 100000 * nums[0] * nums[1];
            long b = 1l * 100000 * nums[n-1] * nums[n-2];
            long c = -1L * 100000 * nums[0] * nums[n-1];
            
        return Math.max(a, Math.max(b, c));
    }
}