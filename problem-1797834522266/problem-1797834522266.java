// Last updated: 21/12/2026, 11:58:42
1class Solution {
2    public int maxProduct(int[] nums) {
3        int currMax = nums[0];
4        int currMin = nums[0];
5        int best = nums[0];
6
7        for (int i = 1; i < nums.length; i++) {
8            int num = nums[i];
9            if (num < 0) {
10                int temp = currMax;
11                currMax = currMin;
12                currMin = temp;
13            }
14            currMax = Math.max(num, currMax * num);
15            currMin = Math.min(num, currMin * num);
16            best = Math.max(best, currMax);
17        }
18
19        return best;
20    }
21}