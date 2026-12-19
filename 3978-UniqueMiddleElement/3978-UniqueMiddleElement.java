// Last updated: 19/12/2026, 22:06:07
class Solution {
    public boolean isMiddleElementUnique(int[] nums) {
        int m = nums[nums.length/2];
        int c = 0;
        for(int num: nums){
            if(num==m) {
                c++;
            }
        }
        return c==1;
    }
}