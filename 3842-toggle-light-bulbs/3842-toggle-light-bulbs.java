class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        HashMap<Integer, Integer> map = new HashMap<>();
        for(int i=0; i<bulbs.size();i++){
            int num = bulbs.get(i);
            map.put(num, map.getOrDefault(num,0)+1);
        }
        List<Integer> list = new ArrayList<>();
        for(Map.Entry<Integer, Integer> entry : map.entrySet()){
            if(entry.getValue()%2!=0){
                list.add(entry.getKey());
            }
        }
        Collections.sort(list);
        return list;
    }
}