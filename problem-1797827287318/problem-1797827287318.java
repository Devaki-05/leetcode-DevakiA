// Last updated: 21/12/2026, 09:58:07
1import java.util.ArrayDeque;
2import java.util.Deque;
3
4class Solution {
5    public int[] maxSlidingWindow(int[] nums, int k) {
6        int n = nums.length;
7        int[] result = new int[n - k + 1];
8        Deque<Integer> deque = new ArrayDeque<>();
9
10        for (int i = 0; i < n; i++) {
11            while (!deque.isEmpty() && deque.peekFirst() <= i - k) {
12                deque.pollFirst();
13            }
14
15            while (!deque.isEmpty() && nums[deque.peekLast()] <= nums[i]) {
16                deque.pollLast();
17            }
18
19            deque.offerLast(i);
20
21            if (i >= k - 1) {
22                result[i - k + 1] = nums[deque.peekFirst()];
23            }
24        }
25
26        return result;
27    }
28}