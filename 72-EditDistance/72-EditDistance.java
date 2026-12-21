// Last updated: 21/12/2026, 09:15:24
1class Solution {
2    public int minDistance(String word1, String word2) {
3        int m = word1.length();
4        int n = word2.length();
5        int[][] dp = new int[m + 1][n + 1];
6
7        for (int i = 0; i <= m; i++) {
8            dp[i][0] = i;
9        }
10        for (int j = 0; j <= n; j++) {
11            dp[0][j] = j;
12        }
13
14        for (int i = 1; i <= m; i++) {
15            for (int j = 1; j <= n; j++) {
16                if (word1.charAt(i - 1) == word2.charAt(j - 1)) {
17                    dp[i][j] = dp[i - 1][j - 1];
18                } else {
19                    int replace = dp[i - 1][j - 1];
20                    int delete = dp[i - 1][j];
21                    int insert = dp[i][j - 1];
22                    dp[i][j] = 1 + Math.min(replace, Math.min(delete, insert));
23                }
24            }
25        }
26
27        return dp[m][n];
28    }
29}