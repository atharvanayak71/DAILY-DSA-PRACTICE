class Solution {
    public List<List<Integer>> findDisappearedNumbers(int[] nums, int lower, int upper) {
        Arrays.sort(nums);
        List<List<Integer>> result = new ArrayList<>();
        long prev = (long) lower - 1;

        for (int i = 0; i < nums.length; i++) {

            if(nums[i]<lower) continue;
            if(nums[i]>upper) break;
            if ((long) nums[i] - prev > 1) {
                List<Integer> temp = new ArrayList<>();
                temp.add((int)(prev + 1));
                temp.add(nums[i] - 1);
                result.add(temp);
            }

            prev = nums[i];
        }

        if ((long) upper > prev) {
            List<Integer> temp = new ArrayList<>();
            temp.add((int)(prev + 1));
            temp.add(upper);
            result.add(temp);
        }

        return result;
    }
}
