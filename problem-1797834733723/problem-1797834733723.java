// Last updated: 21/12/2026, 12:02:13
1import java.util.ArrayDeque;
2import java.util.Deque;
3
4class Solution {
5    public int shortestSubarray(int[] nums, int k) {
6        int n = nums.length;
7        long[] prefix = new long[n + 1];
8        for (int i = 0; i < n; i++) {
9            prefix[i + 1] = prefix[i] + nums[i];
10        }
11
12        Deque<Integer> dq = new ArrayDeque<>();
13        int best = n + 1;
14
15        for (int i = 0; i <= n; i++) {
16            while (!dq.isEmpty() && prefix[i] - prefix[dq.peekFirst()] >= k) {
17                best = Math.min(best, i - dq.pollFirst());
18            }
19            while (!dq.isEmpty() && prefix[i] <= prefix[dq.peekLast()]) {
20                dq.pollLast();
21            }
22            dq.offerLast(i);
23        }
24
25        return best <= n ? best : -1;
26    }
27}