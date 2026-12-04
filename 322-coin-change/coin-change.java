class Solution {
     static int minCoins(int arr[],int i,int t,int n,int dp[][]){
        if(t==0){
            return 0;
        }
        if(i==n){
            return (int)1e9;
        }
        if(dp[i][t]!=-1){
            return dp[i][t];
        }
        int take=Integer.MAX_VALUE;
        if(arr[i]<=t){
            take=1+minCoins(arr,i,t-arr[i],n,dp);
        }
        int nottake=0+minCoins(arr,i+1,t,n,dp);
        return dp[i][t]=Math.min(take,nottake);
    }
    public int coinChange(int[] coins, int amount) {
        int n=coins.length;
        int dp[][]=new int[n][amount+1];
          for(int arr[]:dp){
            Arrays.fill(arr,-1);
        }
        int min=minCoins(coins,0,amount,n,dp);
        
      
        return (min==(int)1e9)?-1:min;
    }
}