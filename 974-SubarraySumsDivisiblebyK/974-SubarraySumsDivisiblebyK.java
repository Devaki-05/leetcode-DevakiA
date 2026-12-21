// Last updated: 21/12/2026, 11:40:54
1class Solution {
2    public int subarraysDivByK(int[] nums, int k) {
3        int[] remainderCount = new int[k];
4        remainderCount[0] = 1;
5
6        int prefixSum = 0;
7        int total = 0;
8
9        for (int num : nums) {
10            prefixSum += num;
11            int rem = ((prefixSum % k) + k) % k;
12            total += remainderCount[rem];
13            remainderCount[rem]++;
14        }
15
16        return total;
17    }
18}