// Last updated: 21/12/2026, 11:54:15
1import java.util.HashMap;
2import java.util.Map;
3
4class Solution {
5    public int findMaxLength(int[] nums) {
6        Map<Integer, Integer> firstIndex = new HashMap<>();
7        firstIndex.put(0, -1);
8
9        int balance = 0;
10        int maxLen = 0;
11
12        for (int i = 0; i < nums.length; i++) {
13            balance += (nums[i] == 0) ? -1 : 1;
14
15            if (firstIndex.containsKey(balance)) {
16                maxLen = Math.max(maxLen, i - firstIndex.get(balance));
17            } else {
18                firstIndex.put(balance, i);
19            }
20        }
21
22        return maxLen;
23    }
24}
25
26