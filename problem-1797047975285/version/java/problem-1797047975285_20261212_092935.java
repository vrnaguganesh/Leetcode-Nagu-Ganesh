// Last updated: 12/12/2026, 9:29:35 AM
1class Solution {
2    public int maxProduct(int[] nums) {
3        int max=nums[0];
4        int min=nums[0];
5        int ans=nums[0];
6        for(int i=1;i<nums.length;i++){
7            if(nums[i]<0){
8                int t=min;
9                min=max;
10                max=t;
11            }
12            max=Math.max(nums[i],max*nums[i]);
13            min=Math.min(nums[i],min*nums[i]);
14            ans=Math.max(ans,max);
15        }
16        
17        return ans;
18    }
19}