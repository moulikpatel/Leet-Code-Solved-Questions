class Solution {
   static  int ways(int arr[],int i,int n,int t,int dp[][]){
        if(t==0){
            return 1;
        }
        if(i==n){
            return 0;
        }
        if(dp[i][t]!=-1){
            return dp[i][t];
        }
        int pick=0;
        if(arr[i]<=t){
            pick=ways(arr,i,n,t-arr[i],dp);
        }
        int notpick=ways(arr,i+1,n,t,dp);
        return dp[i][t]=pick+notpick;
    }
    public int change(int amount, int[] coins) {
        int n=coins.length;
        int dp[][]=new int[n][amount+1];
        for(int arr[]:dp){
            Arrays.fill(arr,-1);
        }
        return ways(coins,0,n,amount,dp);
    }
}