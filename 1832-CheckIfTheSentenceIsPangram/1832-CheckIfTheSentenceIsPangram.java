// Last updated: 19/12/2026, 22:09:05
class Solution {
    public boolean checkIfPangram(String sentence) {
        if(sentence.length()<26) return false;
        for(char ch ='a' ; ch<='z' ;ch++) {
            if(sentence.indexOf(ch) <0) {
                return false;
            }
        }
        return true;
    }
}