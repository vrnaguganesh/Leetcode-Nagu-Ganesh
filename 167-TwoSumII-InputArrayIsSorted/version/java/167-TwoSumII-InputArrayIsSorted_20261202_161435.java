// Last updated: 12/2/2026, 4:14:35 PM
1class Solution {
2    public int[] twoSum(int[] nums, int target) {
3        int s=0;
4        int q=0;
5        int l=0;
6        int r=nums.length-1;
7        while(l<r){
8            if(nums[l]+nums[r]==target && l!=r){
9                s=l+1;
10                q=r+1;
11                break;
12            }
13            else if(nums[l]+nums[r]>target)
14            r--;
15            else
16            l++;
17        }
18        return new int[]{s,q};
19    }
20}