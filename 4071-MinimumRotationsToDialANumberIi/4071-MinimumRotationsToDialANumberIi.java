// Last updated: 19/12/2026, 22:05:30
class Solution {
    int d(int a,int b){
        int x=Math.abs(a-b);
        return Math.min(x,10-x);
    }
    public int minRotations(int n,String s) {
        int ans=d(0,s.charAt(0)-'0');
        for(int i=1;i<n;i++) 
        ans+=d(s.charAt(i-1)-'0',s.charAt(i)-'0');
        int best=ans;
        for(int k=0;k<n;k++) {
            int old=(k==0) ? d(0,s.charAt(0)-'0'):d(s.charAt(k-1)-'0',s.charAt(k)-'0');
            int ne = (k==0)?d(0,s.charAt(n-1)-'0'):d(s.charAt(k-1)-'0',s.charAt(n-1)-'0');
            best=Math.min(best,ans-old+ne);
        }
        return best;
    }
}