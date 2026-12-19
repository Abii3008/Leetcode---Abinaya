// Last updated: 19/12/2026, 22:05:11
class Solution {
    public int[] lastVisitedCell(char[][] grid) {
        int m=grid.length,n=grid[0].length;
        boolean[][]v=new boolean[m][n];
        int r=0,c=0;
        v[0][0]=true;
        while(true) {
            int x=r,y=c;
            char d = grid[r][c];
            if(d=='L')y--;
            if(d=='R')y++;
            if(d=='U')x--;
            if(d=='D')x++;
            if(x<0 || x>=m||y<0||y>=n||v[x][y])
            break;
            r=x;c=y;
            v[r][c]=true;
        }
        return new int[] {r,c};
    }
}