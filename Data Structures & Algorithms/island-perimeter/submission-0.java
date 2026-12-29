class Solution {
    public int islandPerimeter(int[][] g) {
        int m= g.length;
        int n= g[0].length;
        int res=0;
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(g[i][j]==1){
                    res+=(i+1>=m) || g[i+1][j]==0? 1: 0;
                    res+=(j+1>=n) || g[i][j+1]==0? 1: 0;
                    res+=(i-1<0) || g[i-1][j]==0? 1: 0;
                    res+=(j-1<0) || g[i][j-1]==0? 1: 0;
                }
            }
        }
        return res;
    }
}