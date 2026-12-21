// Last updated: 21/12/2026, 11:47:02
1class Solution {
2    public int maxScore(String s) {
3        int totalOnes = 0;
4        for (int i = 0; i < s.length(); i++) {
5            if (s.charAt(i) == '1') {
6                totalOnes++;
7            }
8        }
9
10        int zerosLeft = 0;
11        int onesLeft = 0;
12        int best = 0;
13
14        for (int i = 0; i < s.length() - 1; i++) {
15            if (s.charAt(i) == '0') {
16                zerosLeft++;
17            } else {
18                onesLeft++;
19            }
20            int score = zerosLeft + (totalOnes - onesLeft);
21            if (score > best) {
22                best = score;
23            }
24        }
25
26        return best;
27    }
28}