// Last updated: 12/1/2026, 10:04:10 PM
1class Solution {
2    public void sortColors(int[] nums) {
3        int l=0;
4        int r=nums.length-1;
5        int m=0;
6        while(m<=r){
7            
8            if(nums[m]==0){
9                int t=nums[l];
10                nums[l]=nums[m];
11                nums[m]=t;
12                l++;
13                m++;
14            }
15            else if(nums[m]==1){
16                m++;
17            }
18            else{
19                int y=nums[m];
20                nums[m]=nums[r];
21                nums[r]=y;
22                r--;
23            }
24        }
25        System.out.print(Arrays.toString(nums));
26    }
27}