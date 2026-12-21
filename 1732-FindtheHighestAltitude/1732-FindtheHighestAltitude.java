// Last updated: 21/12/2026, 10:17:44
1class Solution {
2    public int largestAltitude(int[] gain) {
3        int currentAltitude = 0;
4        int maxAltitude = 0;
5
6        for (int g : gain) {
7            currentAltitude += g;
8            if (currentAltitude > maxAltitude) {
9                maxAltitude = currentAltitude;
10            }
11        }
12
13        return maxAltitude;
14    }
15}