class Solution {
    static int findMin(List<List<Integer>> arr,int row,int i,int j,int dp[][]){
        if(i==row-1){
            return arr.get(i).get(j);
        }
        if(dp[i][j]!=(int)1e9){
            return dp[i][j];
        }
        int down=arr.get(i).get(j)+findMin(arr,row,i+1,j,dp);
        int diagonal=arr.get(i).get(j)+findMin(arr,row,i+1,j+1,dp);
        return dp[i][j]=Math.min(down,diagonal);
    }
    public int minimumTotal(List<List<Integer>> triangle) {
        int row=triangle.size();
        int col=triangle.get(row-1).size();
        int dp[][]=new int[row][col];
        for(int arr[]:dp){
            Arrays.fill(arr,(int)1e9);
        }
        return findMin(triangle,row,0,0,dp);
    }
}