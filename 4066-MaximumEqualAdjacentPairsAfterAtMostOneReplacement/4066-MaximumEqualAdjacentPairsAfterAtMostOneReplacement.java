// Last updated: 19/12/2026, 22:05:15
class Solution {
    public int maxEqualAdjacentPairs(int[] nums) {
        int basePairs=0;
        Map<Long,Integer> pairCounts=new HashMap<>();
        for(int i=0;i<nums.length-1;i++) {
            if(nums[i]==nums[i+1]) {
                basePairs++;
            } else {
                long u=Math.min(nums[i],nums[i+1]);
                long v=Math.max(nums[i],nums[i+1]);
                long key = (u<<32) |  v;
                pairCounts.put(key,pairCounts.getOrDefault(key,0)+1);
            }
        }
        int maxGain =0;
        for(int count: pairCounts.values()) {
            maxGain = Math.max(maxGain,count);
        }
        return basePairs+maxGain;
    }
}