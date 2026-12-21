// Last updated: 21/12/2026, 11:42:27
1class Solution {
2    public int minStartValue(int[] nums) {
3        int prefixSum = 0;
4        int minPrefixSum = 0;
5
6        for (int num : nums) {
7            prefixSum += num;
8            if (prefixSum < minPrefixSum) {
9                minPrefixSum = prefixSum;
10            }
11        }
12
13        return Math.max(1, 1 - minPrefixSum);
14    }
15}