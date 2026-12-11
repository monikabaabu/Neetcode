class Solution {
    public int numIslands(char[][] grid) {
        int n = grid.length;
        int m = grid[0].length;
        boolean[][] vis = new boolean[n][m];
        int C=0;
        int[][] dir = {{0,1}, {1,0},{0,-1},{-1,0}};
        for(int i=0;i<n;i++){
            for(int j =0;j<m;j++){
                if(grid[i][j]=='1' && !vis[i][j]) {
                    C++;
                    Queue<int[]> q = new LinkedList<>();
                    q.add(new int[]{i,j});
                    while(!q.isEmpty()){
                        int[] curr = q.poll();
                        int r = curr[0];
                        int c = curr[1];
                        for(int d=0;d<4;d++){
                            int nr = r +  dir[d][0];
                            int nc = c + dir[d][1];
                            if(nr>=0 && nr < n && nc >=0 && nc < m && grid[nr][nc] == '1' && !vis[nr][nc]){
                                vis[nr][nc] = true;
                                q.add(new int[] {nr,nc});
                            }
                        }
                    }
                }
            }
        }
        return C;
    }
}
