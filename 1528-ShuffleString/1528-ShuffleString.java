// Last updated: 19/12/2026, 22:09:47
class Solution {
    public String restoreString(String s, int[] indices) {
        char temp[] = new char[indices.length];
        for(int i=0;i<indices.length;i++) {
            temp[indices[i]] = s.charAt(i);
        }
        return new String(temp);
    }
}