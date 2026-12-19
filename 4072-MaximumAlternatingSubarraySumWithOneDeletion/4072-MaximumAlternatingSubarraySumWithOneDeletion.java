// Last updated: 19/12/2026, 22:05:35
class Solution {
    public long maxAlternatingSum(int[] nums) {
        long p0=nums[0];
        long n0=Long.MIN_VALUE/4;
        long p1=Long.MIN_VALUE/4;
        long n1=Long.MIN_VALUE/4;
        long pp=p0;
        long pn=n0;
        long ans=p0;
        for(int i=1;i<nums.length;i++) {
            long x=nums[i];
            long np0=Math.max(x,n0+x);
            long nn0 = p0-x;
            long np1=Math.max(x,Math.max(n1+x,pn+x));
            long nn1=Math.max(p1-x,pp-x);
            pp=p0;
            pn=n0;
            p0=np0;
            n0=nn0;
            p1=np1;
            n1=nn1;
            ans=Math.max(ans,Math.max(p0,Math.max(n0,Math.max(p1,n1))));  
        }
        return ans;
    }
}