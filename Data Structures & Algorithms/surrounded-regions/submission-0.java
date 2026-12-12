class Solution {
    public void solve(char[][] board) {
        int n = board.length;
        int m = board[0].length;
        boolean[][] vis = new boolean[n][m];
        for(int i=0; i<n ; i++){
            
                if( board[i][0] == 'O') dfs(i,0,vis,board);
                if( board[i][m-1] == 'O') dfs(i,m-1,vis,board);
            
        }
        for(int i=0; i<m ; i++){
            
                if( board[0][i] == 'O')  dfs(0,i,vis,board);
                if( board[n-1][i] == 'O') dfs(n-1,i,vis,board);
            
        }
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(!vis[i][j]) board[i][j] = 'X';
            }
        }
    }
    private static void dfs(int i, int j, boolean[][] vis, char[][] board){
        if(i<0 || i >= board.length || j <0 || j>= board[0].length || vis[i][j] || board[i][j] == 'X') return;
        vis[i][j] = true;
        dfs(i+1,j,vis,board);
        dfs(i-1,j,vis,board);
        dfs(i,j+1,vis,board);
        dfs(i,j-1,vis,board);
    }
}