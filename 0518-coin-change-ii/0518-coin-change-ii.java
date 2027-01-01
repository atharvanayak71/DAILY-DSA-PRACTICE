class Solution {
    public int solve(int index, int amount, int [] coins, int [][] t){
        if(amount == 0){
            return 1;
        }
        if(amount<0){
            return 0;
        }
        if(index>=coins.length){
            return 0;
        }
        if(t[index][amount] != -1){
            return t[index][amount];
        }
            int include = solve(index, amount - coins[index], coins,t);
            int exclude = solve(index+1,amount,coins,t);
        return t[index][amount] = include + exclude;
    }
    public int change(int amount, int[] coins) {
        int [][] t = new int[301][5001];
        for(int i=0; i<t.length; i++){
            Arrays.fill(t[i],-1);
        }
        int index = 0;
        int ans = solve(index, amount, coins, t);
        return ans;
    }
}