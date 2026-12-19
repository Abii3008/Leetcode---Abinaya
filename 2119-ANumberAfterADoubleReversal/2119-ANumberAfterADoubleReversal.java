// Last updated: 19/12/2026, 22:08:27
class Solution {
    public boolean isSameAfterReversals(int num) {
        return num == reverse(reverse(num));
    }

    private int reverse(int n) {
        int rev = 0;
        while (n > 0) {
            rev = rev * 10 + (n % 10);
            n /= 10;
        }
        return rev;
    }
}
 
    