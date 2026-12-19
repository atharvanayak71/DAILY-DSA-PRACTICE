class Solution {
    public boolean isPrefixString(String s, String[] words) {
        
       

        StringBuilder sb = new StringBuilder();
        for(String word: words){
            if(sb.length()<s.length()) sb.append(word);
        }
        
        String y = sb.toString();

        if(s.length()!=y.length()){
            return false;
        }

        for(int i=0;i<s.length();i++){
            if(s.charAt(i) != y.charAt(i)){
                return false;
            }
            
        }
        return true;
    }
}