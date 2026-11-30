class Solution {
    public String removeKdigits(String num, int k) {
        char[] nums = num.toCharArray();
        StringBuilder res = new StringBuilder();
        Stack<Character> stack = new Stack<>();

        for(int i = 0; i<nums.length; i++){
            while(!stack.isEmpty() && i<nums.length && stack.peek()>nums[i] && k>0){
                stack.pop();
                k--;
            }
            stack.push(nums[i]);
        }
        while(k > 0) {
                stack.pop();
                k--;
            }
        while(!stack.isEmpty()){
            res.append(stack.pop());
        }
        res.reverse();
        while(res.length() > 0 && res.charAt(0) == '0'){
            res.deleteCharAt(0);
        }
        return res.length() == 0 ? "0" : res.toString();
    }
}