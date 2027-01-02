class Solution {
    public int secondHighest(String s) {
        ArrayList<Integer> list = new ArrayList<>();
        for(int i=0; i<s.length();i++){
            char ch = s.charAt(i);
            if(Character.isDigit(ch)){
                int num = ch - '0';
                list.add(num);
            }
        }
        int second_max = Integer.MIN_VALUE;
        int max = Integer.MIN_VALUE;
        for(int i=0; i<list.size();i++){
            if(list.get(i)>max){
                second_max = max;
                max = list.get(i);
            }
            else if(list.get(i)>second_max && list.get(i)!=max){
                second_max = list.get(i);
            }
        }
        return second_max == Integer.MIN_VALUE ? -1 : second_max;
    }
}