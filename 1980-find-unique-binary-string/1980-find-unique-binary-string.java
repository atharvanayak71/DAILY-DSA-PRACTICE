class Solution {
    public String findDifferentBinaryString(String[] nums) {
        HashSet<Integer> set = new HashSet<>();
        int n = nums[0].length();
        for(int i=0; i<nums.length; i++){
            int num = Integer.parseInt(nums[i],2);
            set.add(num);
        }

        for(int i=0; i<=Math.pow(2,n)-1; i++){
            if(!set.contains(i)){
                String binary = Integer.toBinaryString(i);
                binary = String.format("%" + n + "s",binary).replace(' ','0');
                return binary;
            }
        }
        return "";
    }
}