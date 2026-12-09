class Solution {
    public int threeSumClosest(int[] nums, int target) {
        int sum = 0;
        int n = nums.length;
        int minSum = 0;
        int closestDiff = Integer.MAX_VALUE;
        int ans = 0;

        Arrays.sort(nums);
        for(int i=0; i<n-2; i++){
            int left = i+1;
            int right = n-1;
            while(left<right){
                sum = nums[i] + nums[left] + nums[right];
                if(Math.abs(target-sum)<closestDiff){
                    closestDiff = Math.abs(target-sum);
                    ans = sum;
                }
                if(sum<target){
                    left++;
                }
                if(sum>target){
                    right--;
                }
                if(sum == target){
                    return sum;
                }
            }
        }
        return ans;
    }
}