class Solution {
    public String resultingString(String s) {
        Stack<Character> stack = new Stack<>();
        StringBuilder res = new StringBuilder();

        for(int i=0; i<s.length(); i++){
            if(!stack.isEmpty() && 
            (Math.abs(stack.peek() - s.charAt(i)) == 1 || 
            Math.abs(stack.peek() - s.charAt(i)) == 25)){
                stack.pop();
                continue;
            }
            stack.push(s.charAt(i));
        }
        while(!stack.isEmpty()){
            char ch = stack.pop();
            res.append(ch);
        }
        return res.reverse().toString();
    }
}