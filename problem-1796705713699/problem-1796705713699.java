// Last updated: 08/12/2026, 10:25:13
1class Solution {
2    public int thirdMax(int[] nums) {
3        
4
5        long first = Long.MIN_VALUE;
6        long second = Long.MIN_VALUE;
7        long third = Long.MIN_VALUE;
8
9        for(int i = 0; i < nums.length; i++) {
10
11            if(nums[i] == first || nums[i] == second || nums[i] == third) {
12                continue;
13            }
14
15            if(nums[i] > first) {
16                third = second;
17                second = first;
18                first = nums[i];
19            }
20            else if(nums[i] > second) {
21                third = second;
22                second = nums[i];
23            }
24            else if(nums[i] > third) {
25                third = nums[i];
26            }
27        }
28
29        if(third == Long.MIN_VALUE) {
30            return (int)first;
31        }
32
33        return (int)third;
34    }
35}
36    