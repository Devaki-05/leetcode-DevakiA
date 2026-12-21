// Last updated: 21/12/2026, 09:00:57
1import java.util.ArrayList;
2import java.util.List;
3
4class Solution {
5    public List<List<Integer>> permute(int[] nums) {
6        List<List<Integer>> result = new ArrayList<>();
7        backtrack(nums, 0, result);
8        return result;
9    }
10
11    private void backtrack(int[] nums, int start, List<List<Integer>> result) {
12        if (start == nums.length) {
13            List<Integer> current = new ArrayList<>(nums.length);
14            for (int num : nums) {
15                current.add(num);
16            }
17            result.add(current);
18            return;
19        }
20
21        for (int i = start; i < nums.length; i++) {
22            swap(nums, start, i);
23            backtrack(nums, start + 1, result);
24            swap(nums, start, i);
25        }
26    }
27
28    private void swap(int[] nums, int i, int j) {
29        int temp = nums[i];
30        nums[i] = nums[j];
31        nums[j] = temp;
32    }
33}