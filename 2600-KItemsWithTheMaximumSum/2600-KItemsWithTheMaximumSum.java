// Last updated: 19/12/2026, 22:07:54
class Solution {
    public int kItemsWithMaximumSum(int numOnes, int numZeros, int numNegOnes, int k) {
      if(numOnes>=k) {
        return k;
      } 
      int result = Math.min(numOnes , k);
      k-=numOnes+numZeros;
      if(k<0) {
        return result;
      }
      result-=Math.min(numNegOnes , k);
      return result;
       }
}