class Solution {
    public long maximumSubarraySum(int[] nums, int k) {
        long sum = 0;
        long maxSum = 0;
        HashMap<Integer,Integer> map = new HashMap<>();

        for(int i=0; i<k; i++){
            sum += nums[i];
            map.put(nums[i], map.getOrDefault(nums[i],0)+1);
        }

        if(map.size()==k){
            maxSum = Math.max(maxSum,sum);
        }

        for(int i=k; i<nums.length; i++){
            sum += nums[i] - nums[i-k];
            map.put(nums[i], map.getOrDefault(nums[i],0)+1);
            int x = nums[i-k];
            map.put(x,map.get(x)-1);

            if(map.get(x) == 0){
                map.remove(x);
            }

            if(map.size()==k){
                maxSum = Math.max(maxSum,sum);
            }
        }
        return maxSum;
    }
}