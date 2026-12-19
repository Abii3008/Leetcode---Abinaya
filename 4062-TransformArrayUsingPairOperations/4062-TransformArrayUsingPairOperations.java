// Last updated: 19/12/2026, 22:05:33
class Solution {
    public boolean canTransform(int[] source, int[] target) {
        long s=0,t=0;
        for(int x:source) s+=x;
        for(int x:target) t+=x;
        return s==t;
    }
}