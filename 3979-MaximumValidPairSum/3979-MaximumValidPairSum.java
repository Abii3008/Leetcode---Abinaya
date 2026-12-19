// Last updated: 19/12/2026, 22:06:24
class Solution {
    public int maxValidPairSum(int[] nums, int k) {
        int n = nums.length;
        int maxLeft = nums[0];
        int ans = Integer.MIN_VALUE;
            for(int j=k;j<n;j++) {
                maxLeft = Math.max(maxLeft,nums[j-k]);
                ans=Math.max(ans,maxLeft+nums[j]);
        }
        return ans;
    }
}