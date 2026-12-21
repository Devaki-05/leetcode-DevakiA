// Last updated: 21/12/2026, 09:03:01
1import java.util.ArrayList;
2import java.util.List;
3
4class Solution {
5    public List<List<Integer>> subsets(int[] nums) {
6        List<List<Integer>> result = new ArrayList<>();
7        backtrack(nums, 0, result, new ArrayList<>());
8        return result;
9    }
10
11    private void backtrack(int[] nums, int start, List<List<Integer>> result, List<Integer> current) {
12        result.add(new ArrayList<>(current));
13
14        for (int i = start; i < nums.length; i++) {
15            current.add(nums[i]);
16            backtrack(nums, i + 1, result, current);
17            current.remove(current.size() - 1);
18        }
19    }
20}