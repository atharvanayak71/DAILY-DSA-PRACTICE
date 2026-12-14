class Solution {
    public String mergeAlternately(String word1, String word2) {
        StringBuilder st = new StringBuilder();
        int e = 0;
        int o = 0;
        while (e < word1.length() || o < word2.length()){
            if(e < word1.length()){
                st.append(word1.charAt(e));
            }
            e++;
            if(o < word2.length()){
                st.append(word2.charAt(o));
            }
            o++;
        }
        return st.toString();
    }
}