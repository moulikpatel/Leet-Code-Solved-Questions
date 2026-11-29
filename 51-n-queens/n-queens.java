class Solution {
    static void nQueens(int leftArr[],int leftupDiagonal[],int leftdownDiagonal[],int n,List<List<String>> result,int col,char board[][]){
        if(col==n){
            List<String> temp=new ArrayList<>();
            for(int i=0;i<n;i++){
                temp.add(new String(board[i]));
            }
            result.add(temp);
            return;
        }

        for(int i=0;i<n;i++){
            if(leftArr[i]!=1 && leftupDiagonal[(n-1)+(col-i)] !=1 && leftdownDiagonal[i+col] !=1 ){
            leftArr[i]=1;
            leftdownDiagonal[col+i]=1;
            leftupDiagonal[(n-1)+(col-i)]=1;
            board[i][col]='Q';
            nQueens(leftArr,leftupDiagonal,leftdownDiagonal,n,result,col+1,board);
            leftArr[i]=0;
            leftdownDiagonal[col+i]=0;
            leftupDiagonal[(n-1)+(col-i)]=0;
            board[i][col]='.';
            }
        }
    }
   
    public List<List<String>> solveNQueens(int n) {
        List<List<String>> result=new ArrayList<>();
        int leftArr[]=new int[n];
        int leftupDiagonal[]=new int[2*n-1];
        int leftdownDiagonal[]=new int[2*n-1];
        char board[][]=new char[n][n];
        for(int i=0;i<n;i++){
            Arrays.fill(board[i],'.');
        }
        nQueens(leftArr,leftupDiagonal,leftdownDiagonal,n,result,0,board);
        return result;



        
    }
}