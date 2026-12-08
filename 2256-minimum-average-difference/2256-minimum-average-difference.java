class Solution {
    public int minimumAverageDifference(int[] nums) {
        long lastSum = 0;
        int lastAvg = 0;

        long startSum = 0;
        int startAvg = 0;
        long minDiff = Long.MAX_VALUE;
        int minIndex = 0;
        for(int i=1; i<nums.length; i++){
            lastSum += nums[i];
        }
        int right = nums.length-1;
        int left = 1;
        int length = right - left + 1;
        if(length != 0) lastAvg = (int) (lastSum/length);

        for(int i=0; i<nums.length; i++){
            startSum += nums[i];
            startAvg = (int) (startSum/(i+1));
            if(i==nums.length-1) lastAvg = 0;
            long diff = Math.abs((long)startAvg- lastAvg);

            if(i != nums.length-1) lastSum = lastSum - nums[i+1];
            
        
            length = nums.length - i - 2;
            if(length != 0) lastAvg = (int) (lastSum/length);

            if(minDiff>diff){
                minDiff = diff;
                minIndex = i;
            }
        }
        return minIndex;
    }
}