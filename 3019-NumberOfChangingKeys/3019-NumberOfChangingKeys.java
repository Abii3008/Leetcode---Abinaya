// Last updated: 19/12/2026, 22:06:57
class Solution {
    public int countKeyChanges(String s) {
        s=s.toLowerCase();
        int c=0;
        for(int i=1;i<s.length();i++) {
            if(s.charAt(i) != s.charAt(i-1)) {
                c++;
            }
        }
        return c;
    }
}