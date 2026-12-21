// Last updated: 21/12/2026, 10:11:03
1class Solution {
2    public int[] searchRange(int[] nums, int target) {
3        int first = findBound(nums, target, true);
4        if (first == -1) {
5            return new int[]{-1, -1};
6        }
7        int last = findBound(nums, target, false);
8        return new int[]{first, last};
9    }
10
11    private int findBound(int[] nums, int target, boolean isFirst) {
12        int left = 0;
13        int right = nums.length - 1;
14        int bound = -1;
15
16        while (left <= right) {
17            int mid = left + (right - left) / 2;
18            if (nums[mid] == target) {
19                bound = mid;
20                if (isFirst) {
21                    right = mid - 1;
22                } else {
23                    left = mid + 1;
24                }
25            } else if (nums[mid] < target) {
26                left = mid + 1;
27            } else {
28                right = mid - 1;
29            }
30        }
31
32        return bound;
33    }
34}