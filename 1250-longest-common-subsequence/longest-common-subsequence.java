class Solution {
    int fmax(String s1,String s2,int n1,int n2,int i,int j,int dp[][]){

        if(i>=n1 || j>=n2){
            return 0;
        }
        if(dp[i][j]!=-1){
            return dp[i][j];
        }

        if(s1.charAt(i)==s2.charAt(j)){
            return 1+fmax(s1,s2,n1,n2,i+1,j+1,dp);
        }
        int skips1=fmax(s1,s2,n1,n2,i+1,j,dp);
        int skips2=fmax(s1,s2,n1,n2,i,j+1,dp);
        return dp[i][j]=Math.max(skips1,skips2);
    }
    public int longestCommonSubsequence(String text1, String text2) {
        
        int n1=text1.length();
        int n2=text2.length();
        int dp[][]=new int[n1+1][n2+1];
        for(int arr[]:dp){
            Arrays.fill(arr,-1);
        }
        return fmax(text1,text2,n1,n2,0,0,dp);
    }
}