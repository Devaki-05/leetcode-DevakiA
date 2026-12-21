// Last updated: 21/12/2026, 11:55:09
1import java.util.HashMap;
2import java.util.Map;
3
4class Solution {
5    public boolean checkSubarraySum(int[] nums, int k) {
6        Map<Integer, Integer> remainderIndex = new HashMap<>();
7        remainderIndex.put(0, -1);
8
9        int prefixSum = 0;
10
11        for (int i = 0; i < nums.length; i++) {
12            prefixSum += nums[i];
13            int rem = prefixSum % k;
14
15            if (remainderIndex.containsKey(rem)) {
16                if (i - remainderIndex.get(rem) >= 2) {
17                    return true;
18                }
19            } else {
20                remainderIndex.put(rem, i);
21            }
22        }
23
24        return false;
25    }
26}