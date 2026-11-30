// Last updated: 30/11/2026, 19:14:11
1class Solution {
2    public void reverseString(char[] s) {
3        int l = 0;
4        int r = s.length - 1;
5        while (l < r) {
6            char temp = s[l];
7            s[l] = s[r];
8            s[r] = temp;
9            l++;
10            r--;
11        }
12    }
13}