// Last updated: 19/12/2026, 22:05:56
class Solution {
    public int maxDigitRange(int[] nums) {
        int maxRange=0,sum=0;
        for(int n:nums) {
            int t=n,max=0,min=9;
            while(t>0){
                int d=t%10;
                max=Math.max(max,d);
                min=Math.min(min,d);
                t/=10;
            }
            maxRange=Math.max(maxRange,max-min);
        }
        for(int n:nums) {
            int t=n,max=0,min=9;
            while(t>0) {
                int d=t%10;
                max=Math.max(max,d);
                min=Math.min(min,d);
                t/=10;
            }
            if(max-min==maxRange) sum+=n;
        }
        return sum;
    }
}