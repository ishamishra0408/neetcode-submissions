class Solution {
    private static int[][] directions={{1,0},{-1,0},{0,1},{0,-1}};
    public int maxAreaOfIsland(int[][] grid) {
        int row= grid.length, col= grid[0].length;
        int area=0;
        for(int r=0;r<row; r++){
            for(int c=0;c<col;c++){
                if(grid[r][c]==1){
                    area=Math.max(area, dfs(grid, r, c));
                }
            }
        }
        return area;
    }

    private int dfs(int[][] g, int r, int c){
        if(r<0 || r>=g.length || c<0 || c>=g[0].length || g[r][c]==0){
            return 0;
        }
        g[r][c]=0;
        int res=1;
        for(int[] d: directions){
            res+= dfs(g, r+d[0], c+d[1]);
        }
        return res;
    }
}
