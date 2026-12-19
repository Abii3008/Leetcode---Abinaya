// Last updated: 19/12/2026, 22:17:08
class Solution {
    public String reverseWords(String s) {
        String[] str = s.trim().split("\\s+");
        String out = "";
        for(int i=str.length-1;i>0;i--) {
            out+=str[i]+ " ";
        }
        return out + str[0];
    }
}