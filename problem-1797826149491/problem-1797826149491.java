// Last updated: 21/12/2026, 09:39:09
1class Solution {
2    public int maxCoins(int[] nums) {
3        int n = nums.length;
4        int[] arr = new int[n + 2];
5        arr[0] = 1;
6        arr[n + 1] = 1;
7        for (int i = 0; i < n; i++) {
8            arr[i + 1] = nums[i];
9        }
10
11        int[][] dp = new int[n + 2][n + 2];
12
13        for (int len = 2; len <= n + 1; len++) {
14            for (int left = 0; left + len <= n + 1; left++) {
15                int right = left + len;
16                for (int k = left + 1; k < right; k++) {
17                    int coins = dp[left][k] + arr[left] * arr[k] * arr[right] + dp[k][right];
18                    if (coins > dp[left][right]) {
19                        dp[left][right] = coins;
20                    }
21                }
22            }
23        }
24
25        return dp[0][n + 1];
26    }
27}