class Solution {

    private int direction[][] = {{1,0},{-1,0},{0,1},{0,-1}};
    public int numIslands(char[][] grid) {
        int row= grid.length, col = grid[0].length;
        int islands=0;
        for(int r=0;r<row;r++){
            for(int c=0;c<col;c++){
                if(grid[r][c]=='1'){
                    dfs(grid, r, c);
                    islands++;
                }
            }
        }
        return islands;
    }

    private void dfs( char[][] g, int r, int c){
        if(r<0 || r>=g.length || c<0 || c>=g[0].length || g[r][c]=='0'){
            return;
        }
        g[r][c]='0';
        for(int d[]: direction){
            dfs(g, r+d[0], c+d[1]);
        }
    } 
}
