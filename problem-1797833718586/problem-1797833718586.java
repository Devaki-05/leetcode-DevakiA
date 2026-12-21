// Last updated: 21/12/2026, 11:45:18
1class Solution {
2    public int maximumPopulation(int[][] logs) {
3        int[] diff = new int[101]; // 1950..2050 inclusive
4
5        for (int[] log : logs) {
6            diff[log[0] - 1950]++;
7            diff[log[1] - 1950]--;
8        }
9
10        int currPop = 0;
11        int maxPop = 0;
12        int ansYear = 1950;
13
14        for (int i = 0; i < 101; i++) {
15            currPop += diff[i];
16            if (currPop > maxPop) {
17                maxPop = currPop;
18                ansYear = 1950 + i;
19            }
20        }
21
22        return ansYear;
23    }
24}