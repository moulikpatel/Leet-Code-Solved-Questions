class Solution {
   static int findMin(int i,int j,int arr[][],int dp[][]){
      if(j<0 || j>=arr[0].length){
            return (int)1e9;
        }
        if(i==0){
            return arr[i][j];
        }
        if(dp[i][j]!=Integer.MAX_VALUE){
            return dp[i][j];
        }
        int up=arr[i][j]+findMin(i-1,j,arr,dp);
        int rightDiagonal=arr[i][j]+findMin(i-1,j+1,arr,dp);
        int leftDiagonal=arr[i][j]+findMin(i-1,j-1,arr,dp);

        return dp[i][j]=Math.min(up,Math.min(rightDiagonal,leftDiagonal));

    }
    public int minFallingPathSum(int[][] matrix) {
        int row=matrix.length;
        int col=matrix[0].length;
        int min=Integer.MAX_VALUE;
        int dp[][]=new int[row][col];
        for(int arr[]:dp){
            Arrays.fill(arr,Integer.MAX_VALUE);
        }
        for(int j=0;j<col;j++){
           min=Math.min(min,findMin(row-1,j,matrix,dp));
        }
        return min;
    }
}