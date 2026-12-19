// Last updated: 19/12/2026, 22:06:40
class Solution {
    public boolean checkGoodInteger(int n) {
        int dS = 0;
        int sS = 0;
        int temp = n;
        while(temp>0) {
            int digit = temp%10;
            dS += digit;
            sS += digit * digit;
            temp/= 10;
        }
        return (sS - dS) >= 50;
    }
}