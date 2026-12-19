// Last updated: 19/12/2026, 22:13:50
class Solution {
    public int search(int[] nums, int target) {
        int n = nums.length;
        int low =  0 , high = n-1;
        while(low<=high){
            int mid = (low+high)/2;
            if(nums[mid] == target)
                return mid;
            else if(nums[mid]<target)
                low = mid +1;
            else 
                high = mid -1;
        }
        return -1;
        
    }
}