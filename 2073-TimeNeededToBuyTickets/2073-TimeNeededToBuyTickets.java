// Last updated: 19/12/2026, 22:08:29
class Solution {
    public int timeRequiredToBuy(int[] tickets, int k) {
        int t = 0;
        for (int i = 0; i < tickets.length; i++) {
            if (i <= k)
                t += Math.min(tickets[i], tickets[k]);
            else
                t += Math.min(tickets[i], tickets[k] - 1);
        }
        return t;
    }
}