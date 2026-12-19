// Last updated: 19/12/2026, 22:08:09
class Solution {
    public int numberOfCuts(int n) {
        if (n == 1) return 0;          
        if (n % 2 == 0) return n / 2;  
        return n;                      
    }
}
