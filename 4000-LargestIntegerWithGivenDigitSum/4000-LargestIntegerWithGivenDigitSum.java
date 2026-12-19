// Last updated: 19/12/2026, 22:06:08
class Solution {
    public int largestInteger(int n, int s) {
        if(s==0) return 0;
        if(s>9*n) return -1;
        int ans=0;
        while(n--> 0) {
            int d=Math.min(9,s);
            ans=ans*10+d;
            s-=d;
        }
        return ans;
    }
}