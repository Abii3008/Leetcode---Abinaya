// Last updated: 19/12/2026, 22:13:39
class Solution {
    public boolean rotateString(String s, String goal) {
        if(s.length()!= goal.length()) {
            return false;
        }
        return (s+s).contains(goal);
    }
}