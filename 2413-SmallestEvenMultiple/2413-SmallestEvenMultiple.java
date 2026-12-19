// Last updated: 19/12/2026, 22:08:16
class Solution {
    public int smallestEvenMultiple(int n) {
        if(n % 2==0) {
            return n;   
        } else {
            return 2*n;
        }
        
    }
}