// Last updated: 19/12/2026, 22:12:37
class Solution {
    public int fib(int n) {
        int first=0;
        int second=1;
        int res=0;
        if(n<=1) return n;
        for(int i=2;i<=n;i++) {
            res= first+second;
            first=second;
            second=res;
        }
        return res;
    }
}