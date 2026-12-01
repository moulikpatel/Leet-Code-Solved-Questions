class Solution {
    static int getuniquePaths(int i,int j,int dp[][]){
        if(i==0 && j==0){
            return 1;
        }
        if(i<0 || j<0){
            return 0;
        }
        if(dp[i][j]!=-1){
            return dp[i][j];
        }
        int left=getuniquePaths(i,j-1,dp);
        int up=getuniquePaths(i-1,j,dp);
        return dp[i][j]= left+up;
    }
    public int uniquePaths(int m, int n) {
        int dp[][]=new int[m][n];
        for(int arr[]:dp ){
            Arrays.fill(arr,-1);
        }
      return  getuniquePaths(m-1,n-1,dp);
    }
}