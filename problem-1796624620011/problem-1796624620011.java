// Last updated: 07/12/2026, 11:53:40
1class Solution {
2    public int climbStairs(int n) {
3        if(n<=2){
4            return n;
5        }
6        int a =1;
7        int b =2;
8        for(int i=3;i<=n;i++){
9            int t = a+b;
10            a=b;
11            b=t;
12        }
13        return b;
14    }
15}