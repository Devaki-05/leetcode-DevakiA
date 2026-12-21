// Last updated: 21/12/2026, 09:13:24
1import java.util.Arrays;
2
3class Solution {
4    public int coinChange(int[] coins, int amount) {
5        int max = amount + 1;
6        int[] dp = new int[amount + 1];
7        Arrays.fill(dp, max);
8        dp[0] = 0;
9
10        for (int i = 1; i <= amount; i++) {
11            for (int coin : coins) {
12                if (i - coin >= 0) {
13                    dp[i] = Math.min(dp[i], dp[i - coin] + 1);
14                }
15            }
16        }
17
18        return dp[amount] > amount ? -1 : dp[amount];
19    }
20}