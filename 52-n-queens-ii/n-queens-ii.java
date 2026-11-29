class Solution {
    static void nqueens(int n,int leftarr[],int leftDown[],int leftUp[],List<List<String>> result,char[][] board,int col){

        if(col==n){
            List<String> temp=new ArrayList<>();
            for(int i=0;i<n;i++){
                temp.add(new String(board[i]));
            }
            result.add(temp);
            return;
        }
        for(int row=0;row<n;row++){
            if(leftarr[row]!=1 && leftDown[row+col] !=1 && leftUp[(n-1)+(col-row)]!=1){
                board[col][row]='Q';
                leftarr[row]=1;
                leftDown[row+col]=1;
                leftUp[(n-1)+(col-row)]=1;
                nqueens(n,leftarr,leftDown,leftUp,result,board,col+1);
                board[col][row]='.';
                leftarr[row]=0;
                leftDown[row+col]=0;
                leftUp[(n-1)+(col-row)]=0;
            }
        }
    }
    public int totalNQueens(int n) {
        List<List<String>> result=new ArrayList<>();
        char board[][]=new char[n][n];
        int leftarr[]=new int[n];
        int leftDown[]=new int[2*n-1];
        int leftUp[]=new int[2*n-1];
        for(int i=0;i<n;i++){
            Arrays.fill(board[i],'.');
        }
        nqueens(n,leftarr,leftDown,leftUp,result,board,0);
        return result.size();

    }
}