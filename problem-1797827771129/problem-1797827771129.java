// Last updated: 21/12/2026, 10:06:11
1class Solution {
2    public int findMin(int[] nums) {
3        int left = 0;
4        int right = nums.length - 1;
5
6        while (left < right) {
7            int mid = left + (right - left) / 2;
8            if (nums[mid] > nums[right]) {
9                left = mid + 1;
10            } else {
11                right = mid;
12            }
13        }
14
15        return nums[left];
16    }
17}