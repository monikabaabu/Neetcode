class Solution {
    public int orangesRotting(int[][] grid) {
        int n = grid.length;
        int m = grid[0].length;
        boolean[][] vis = new boolean[n][m];
        Queue<int[]> q = new LinkedList<>();
        int fresh =0;
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(grid[i][j]==2) q.add(new int[]{i,j,0});
                if(grid[i][j]==1) fresh++;
            }
        }
        int[][] dir  = {{1,0},{0,1},{-1,0},{0,-1}};
        int max =0;
        int rot=0;
        while(!q.isEmpty()){
            int[] curr = q.poll();
            int r = curr[0];
            int c = curr[1];
            int t = curr[2];
            max = Math.max(max,t);
            for(int i=0;i<4;i++){
                int nr = dir[i][0] + r;
                int nc = dir[i][1] + c;
                if(nr>=0 && nr < n && nc >= 0 && nc < m && grid[nr][nc] == 1 && !vis[nr][nc] ){
                    vis[nr][nc] = true;
                    q.add(new int[]{nr,nc,t+1});
                    rot++;
                }
            }
        }
        return fresh-rot == 0 ? max : -1;
    }
}
