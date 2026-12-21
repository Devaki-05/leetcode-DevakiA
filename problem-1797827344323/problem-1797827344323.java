// Last updated: 21/12/2026, 09:59:04
1class Solution {
2    public int trap(int[] height) {
3        int left = 0;
4        int right = height.length - 1;
5        int leftMax = 0;
6        int rightMax = 0;
7        int water = 0;
8
9        while (left < right) {
10            if (height[left] < height[right]) {
11                if (height[left] >= leftMax) {
12                    leftMax = height[left];
13                } else {
14                    water += leftMax - height[left];
15                }
16                left++;
17            } else {
18                if (height[right] >= rightMax) {
19                    rightMax = height[right];
20                } else {
21                    water += rightMax - height[right];
22                }
23                right--;
24            }
25        }
26
27        return water;
28    }
29}