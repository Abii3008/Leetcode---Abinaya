// Last updated: 07/12/2026, 14:30:55
1class Solution {
2    public int maxProfit(int[] prices) {
3        int n = prices.length;
4        int buy=prices[0];
5        int profit = 0;
6        for(int i=0;i<n;i++) {
7            buy=Math.min(buy,prices[i]);
8            profit=Math.max(profit,prices[i]-buy);
9        }
10        return profit;
11    }
12}