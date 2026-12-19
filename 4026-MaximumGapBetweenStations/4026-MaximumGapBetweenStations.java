// Last updated: 19/12/2026, 22:06:43
class Solution {
    public int maximumGap(String skill, String station) {
        int n = skill.length(),m=station.length();
        int[] pre = new int[n],suf=new int[n];
        int p=0;
        for(int i=0;i<n;i++) {
            while(station.charAt(p) != skill.charAt(i)) p++;
            pre[i]=p++;
        }
        p=m-1;
        for(int i=n-1;i>=0;i--) {
            while(station.charAt(p)!=skill.charAt(i)) p--;
            suf[i] =p--;
        }
        int ans =0;
        for(int i=1;i<n;i++) 
            ans=Math.max(ans,suf[i]-pre[i-1]);
        return ans;
    }
}