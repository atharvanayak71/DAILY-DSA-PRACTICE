class Solution {
    public double findMaxAverage(int[] nums, int k) {
        double maxAvg = Integer.MIN_VALUE;
        double avg = Integer.MIN_VALUE;
        double sum = 0;
        if(nums.length == 1){
            return (double) nums[0];
        }
        for(int i=0; i<k; i++){
            sum += nums[i];
        }
        avg = sum/k;
        maxAvg = Math.max(maxAvg, avg);
    for(int i = k; i<nums.length; i++){
        sum = sum + nums[i] - nums[i-k];
        avg = sum/k;
        maxAvg = Math.max(maxAvg, avg);
    }
    return maxAvg;
}
}