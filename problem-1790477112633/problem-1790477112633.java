// Last updated: 27/09/2026, 08:15:12
1class Solution {
2    public int maxEqualAdjacentPairs(int[] nums) {
3        int n = nums.length;
4        int basePairs = 0;
5        Map<Long,Integer>pairCounts = new HashMap<>();
6        for(int i=0;i<n-1;i++){
7            if(nums[i]==nums[i+1]){
8                basePairs++;
9            }else{
10                int u = Math.min(nums[i],nums[i+1]);
11                int v = Math.max(nums[i],nums[i+1]);
12                long key =(((long)u)<<32) |(v& 0xFFFFFFFFL);
13                pairCounts.put(key,pairCounts.getOrDefault(key,0)+1);
14            }
15        }
16        int maxGain =0;
17        for(int count :pairCounts.values()){
18            maxGain =Math.max(maxGain,count);
19        }
20        return basePairs+maxGain;
21    }
22}