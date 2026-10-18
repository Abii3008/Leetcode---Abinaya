// Last updated: 18/10/2026, 08:30:42
1class Solution {
2    public int[] lastVisitedCell(char[][] grid) {
3        int m=grid.length,n=grid[0].length;
4        boolean[][]v=new boolean[m][n];
5        int r=0,c=0;
6        v[0][0]=true;
7        while(true) {
8            int x=r,y=c;
9            char d = grid[r][c];
10            if(d=='L')y--;
11            if(d=='R')y++;
12            if(d=='U')x--;
13            if(d=='D')x++;
14            if(x<0 || x>=m||y<0||y>=n||v[x][y])
15            break;
16            r=x;c=y;
17            v[r][c]=true;
18        }
19        return new int[] {r,c};
20    }
21}