class Solution {
    public boolean isIsomorphic(String s, String t) {
        int n = s.length();
        if(s.length() != t.length()){
            return false;
        }
        for(int i=0; i<n; i++){
            for(int j=i+1; j<n;j++){
                if(s.charAt(i) == s.charAt(j) &&
                    t.charAt(i) != t.charAt(j)){
                        return false;
                    }
                
                if(t.charAt(i) == t.charAt(j) &&
                    s.charAt(i) != s.charAt(j)){
                        return false;
                    }
            }
        }
        return true;
    }
}