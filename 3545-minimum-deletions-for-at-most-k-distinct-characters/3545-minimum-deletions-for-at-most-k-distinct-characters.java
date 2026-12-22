import java.util.*;
class Solution {
    public int minDeletion(String s, int k) {
        int deletions = 0;
        HashMap<Character, Integer> map = new HashMap<>();
        for(int i=0; i<s.length();i++){
            char ch = s.charAt(i);
            map.put(ch, map.getOrDefault(ch,0)+1);
        }
        int remove = map.size()-k;
        if(remove<=0) return 0;
        
        ArrayList<Integer> list = new ArrayList<>();
        for(int value : map.values()){
            list.add(value);
        }
        Collections.sort(list);
        for(int i=0; i<remove; i++){
            deletions += list.get(i);
        }
        return deletions;
    }
}