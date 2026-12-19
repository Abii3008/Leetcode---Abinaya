// Last updated: 19/12/2026, 22:10:25
class Solution {
    public boolean checkIfExist(int[] arr) {
        Set<Integer> set = new HashSet<>();
        for(int i:arr) {
            if(set.contains(i*2) || (i%2==0 && set.contains(i/2))){
                return true;
            }
            set.add(i);
        }
        return false;
    }
}