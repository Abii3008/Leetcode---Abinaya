// Last updated: 24/12/2026, 10:07:10
1
2class Solution {
3    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
4        if (nums1.length > nums2.length) {
5            return findMedianSortedArrays(nums2, nums1);
6        }
7        int n = nums1.length;
8        int m = nums2.length;
9        int low = 0;
10        int high = n;
11        while (low <= high) {
12            int cut1 = (low + high) / 2;
13            int cut2 = (n + m + 1) / 2 - cut1;
14            int left1 = (cut1 == 0) ? Integer.MIN_VALUE : nums1[cut1 - 1];
15            int right1 = (cut1 == n) ? Integer.MAX_VALUE : nums1[cut1];
16            int left2 = (cut2 == 0) ? Integer.MIN_VALUE : nums2[cut2 - 1];
17            int right2 = (cut2 == m) ? Integer.MAX_VALUE : nums2[cut2];
18            if (left1 <= right2 && left2 <= right1) {
19                if ((n + m) % 2 == 0) {
20                    return (Math.max(left1, left2)
21                          + Math.min(right1, right2)) / 2.0;
22                } else {
23                    return Math.max(left1, left2);
24                }
25            }
26            else if (left1 > right2) {
27                high = cut1 - 1;
28            }
29            else {
30                low = cut1 + 1;
31            }
32        }
33        return 0.0;
34    }
35}
36