// Last updated: 19/12/2026, 22:07:34
class Solution {
    public int distanceTraveled(int mainTank, int additionalTank) {
        return(mainTank + Math.min((mainTank - 1)/4, additionalTank)) * 10;
    }
}