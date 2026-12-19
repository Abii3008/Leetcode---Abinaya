// Last updated: 19/12/2026, 22:08:08
class Solution {
    public int passThePillow(int n, int time) {
        int cycle = 2 * (n - 1);
        int t = time % cycle;
        if (t < n) {
            return 1 + t;
        } else {
            return n - (t - (n - 1));
        }
    }
}
