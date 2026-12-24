// Last updated: 24/12/2026, 11:18:02
1class Solution {
2    public String convert(String s, int numRows) {
3        if (numRows == 1 || numRows >= s.length()) {
4            return s;
5        }
6        String[] rows = new String[numRows];
7        for (int i = 0; i < numRows; i++) {
8            rows[i] = "";
9        }
10        int r = 0;
11        int direction = 1;
12        for (int i = 0; i < s.length(); i++) {
13            rows[r] = rows[r] + s.charAt(i);
14            if (r == numRows - 1) {
15                direction = -1;
16            }
17            else if (r == 0) {
18                direction = 1;
19            }
20            r = r + direction;
21        }
22        String result = "";
23        for (int i = 0; i < numRows; i++) {
24            result = result + rows[i];
25        }
26        return result;
27    }
28}
29