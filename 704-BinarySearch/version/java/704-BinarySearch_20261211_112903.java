// Last updated: 12/11/2026, 11:29:03 AM
1class Solution {
2    public int search(int[] nums, int target) {
3        int l=0;
4        int h=nums.length-1;
5        int m=0;
6        while(l<=h){
7            m=(l+h)/2;
8            if(nums[m]==target){
9                return m;
10            }
11            else if(nums[m]<target){
12                l=m+1;
13            }
14            else
15            h=m-1;
16        }
17        return -1;
18    }
19}