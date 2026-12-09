// Last updated: 12/9/2026, 4:08:53 PM
1class Solution {
2    public int maxSubArray(int[] nums) {
3        int s=0;
4        int m=Integer.MIN_VALUE;
5        for(int i=0;i<nums.length;i++){
6            
7            s+=nums[i];
8             m=Math.max(m,s);
9            if(s<0)
10            s=0;
11            
12           
13        }
14        return m;
15    }
16}