// Last updated: 19/12/2026, 22:05:17
class Solution {
    public int[] rearrangeArray(int[] nums) {
        int[] freq = new int[101];
        for(int x: nums) {
            freq[x]++;
        }
        int[] ans = new int [nums.length];
        int idx=0;
        while(idx<nums.length) {
            for(int v=1;v<=100;v++) {
                if(freq[v] > 0) {
                    ans[idx++]=v;
                    freq[v]--;
                }
            }
        }
        return ans;
    }
}