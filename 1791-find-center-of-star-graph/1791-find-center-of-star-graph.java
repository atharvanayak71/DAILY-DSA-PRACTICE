class Solution {
    public int findCenter(int[][] edges) {
        HashMap<Integer, Integer> map = new HashMap<>();
        int centre = -1;
        int max_value = Integer.MIN_VALUE;
        for(int i=0; i<edges.length;i++){
            for(int j=0; j<edges[i].length;j++){
                map.put(edges[i][j], map.getOrDefault(edges[i][j],0)+1);
            }
        }
        for(Map.Entry<Integer, Integer> entry : map.entrySet()){
            if(entry.getValue()>max_value){
                max_value = entry.getValue();
                centre = entry.getKey();
            }
        }
        return centre;
    }
}