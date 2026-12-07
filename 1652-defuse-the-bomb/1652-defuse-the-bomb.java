class Solution {
    public int[] decrypt(int[] code, int k) {
        int sum = 0;
        int negSum = 0;
        int n = code.length;
        int [] copy = Arrays.copyOf(code, code.length);

        for(int i=1; i<=k; i++){
            sum += code[i%n];
        }
            if(k<0){
                for(int i=n-1; i>=n+k; i--){
                negSum += code[i];
            }
        }
        
        for(int i=0; i<n; i++){
            
            if(k>0){
                copy[i] = sum;
                sum = sum + code[(i+1+k)%n] - code[(i+1)%n]; 
            }
            if(k<0){
                copy[i] = negSum;
                negSum = negSum - code[Math.floorMod(n+k+i,n)] + code[i];
            }
            if(k==0){
                copy[i] = 0;
            }
        }
        return copy;
    }
}