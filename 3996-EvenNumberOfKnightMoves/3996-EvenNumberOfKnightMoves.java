// Last updated: 19/12/2026, 22:05:47
class Solution {
    public boolean canReach(int[] start, int[] target) {
        int startSum =start[0]+start[1];
        int targetSum = target[0]+target[1];
        return (startSum % 2) == (targetSum % 2);
    }
}