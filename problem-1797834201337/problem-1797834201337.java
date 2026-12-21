// Last updated: 21/12/2026, 11:53:21
1import java.util.HashMap;
2import java.util.Map;
3
4class Solution {
5    public int subarraySum(int[] nums, int k) {
6        Map<Integer, Integer> prefixCount = new HashMap<>();
7        prefixCount.put(0, 1);
8
9        int prefixSum = 0;
10        int total = 0;
11
12        for (int num : nums) {
13            prefixSum += num;
14            total += prefixCount.getOrDefault(prefixSum - k, 0);
15            prefixCount.put(prefixSum, prefixCount.getOrDefault(prefixSum, 0) + 1);
16        }
17
18        return total;
19    }
20}