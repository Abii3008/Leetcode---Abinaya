// Last updated: 19/12/2026, 22:08:52
class Solution {
    public boolean makeEqual(String[] words) {
        int n=words.length;
        int[] totalFreq = new int[26];
        for(String str : words) {
            for(char ch:str.toCharArray()) {
                totalFreq[ch -'a']++;
            }
        }
        for(int count:totalFreq) {
            if(count % n>0 || count%n<0) return false;
        }
        return true;
    }
}