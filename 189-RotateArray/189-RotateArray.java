// Last updated: 21/12/2026, 10:09:44
1class Solution {
2    public void rotate(int[] nums, int k) {
3        int n = nums.length;
4        if (n <= 1) {
5            return;
6        }
7
8        k %= n;
9        if (k == 0) {
10            return;
11        }
12
13        reverse(nums, 0, n - 1);
14        reverse(nums, 0, k - 1);
15        reverse(nums, k, n - 1);
16    }
17
18    private void reverse(int[] nums, int left, int right) {
19        while (left < right) {
20            int temp = nums[left];
21            nums[left] = nums[right];
22            nums[right] = temp;
23            left++;
24            right--;
25        }
26    }
27}