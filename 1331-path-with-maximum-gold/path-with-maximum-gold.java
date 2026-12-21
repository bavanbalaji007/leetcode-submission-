class Solution {
    int[] dir={-1,0,1,0,-1};
    public int dfs(int[][] grid,int r,int c, boolean[][] vis){
        vis[r][c]=true;
        int max=0;
        for(int i=0;i<4;i++){
            int cr=dir[i]+r;
            int cc=dir[i+1]+c;
            if(cr>=0 && cr<grid.length&&cc>=0 && cc<grid[0].length && !vis[cr][cc] && grid[cr][cc]>0){
                max=Math.max(max,dfs(grid,cr,cc,vis));
            }
        }
        vis[r][c]=false;
        return grid[r][c]+max;
    }
    public int getMaximumGold(int[][] grid) {
        int M=grid.length;
        int N=grid[0].length;
        boolean[][] vis=new boolean[M][N];
        int ans=0;
        for(int i=0;i<M;i++){
            for(int j=0;j<N;j++){
                if(grid[i][j]>0){
                    ans=Math.max(ans,dfs(grid,i,j,vis));
                }
            }
        }
        return ans;
    }
}