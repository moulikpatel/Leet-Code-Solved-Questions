class Solution {
  static int  uniquePaths(int row,int col,int dp[][],int arr[][]){
    if(row>=0 && col>=0 && arr[row][col]==1){
        return 0;
    }
    if(row==0 && col==0){
    return 1;
    }
    if(row<0 || col<0){
        return 0;
    }
    if(dp[row][col]!=-1){
        return dp[row][col];
    }
    int up=uniquePaths(row-1,col,dp,arr);
    int left=uniquePaths(row,col-1,dp,arr);
    return dp[row][col]=up+left;
    }
    public int uniquePathsWithObstacles(int[][] arr) {
        int rows=arr.length;
        int cols=arr[0].length;
        int dp[][]=new int[rows][cols];
        for(int temp[]:dp){
            Arrays.fill(temp,-1);
        }
        return uniquePaths(rows-1,cols-1,dp,arr);
    }
}