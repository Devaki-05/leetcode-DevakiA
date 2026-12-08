// Last updated: 08/12/2026, 09:18:51
1class Solution {
2    public int findMaxConsecutiveOnes(int[] nums) {
3        int c =0;
4        int max=0;
5        for(int i=0;i<=nums.length-1;i++){
6            if(nums[i]==1){
7                c++;
8                if(c>max){
9                    max=c;
10                }
11                }else{
12                    c=0;
13            }
14
15        }
16        return max;
17    }
18}