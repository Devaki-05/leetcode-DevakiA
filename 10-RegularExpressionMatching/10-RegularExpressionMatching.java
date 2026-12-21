// Last updated: 21/12/2026, 09:33:29
1class Solution {
2    public boolean isMatch(String s, String p) {
3        int m = s.length();
4        int n = p.length();
5        boolean[][] dp = new boolean[m + 1][n + 1];
6
7        dp[0][0] = true;
8        for (int j = 2; j <= n; j++) {
9            if (p.charAt(j - 1) == '*') {
10                dp[0][j] = dp[0][j - 2];
11            }
12        }
13
14        for (int i = 1; i <= m; i++) {
15            for (int j = 1; j <= n; j++) {
16                char pc = p.charAt(j - 1);
17                if (pc == '*') {
18                   
19                    dp[i][j] = dp[i][j - 2];
20
21                   
22                    char prev = p.charAt(j - 2);
23                    if (prev == s.charAt(i - 1) || prev == '.') {
24                        dp[i][j] = dp[i][j] || dp[i - 1][j];
25                    }
26                } else if (pc == '.' || pc == s.charAt(i - 1)) {
27                    dp[i][j] = dp[i - 1][j - 1];
28                }
29            }
30        }
31
32        return dp[m][n];
33    }
34}