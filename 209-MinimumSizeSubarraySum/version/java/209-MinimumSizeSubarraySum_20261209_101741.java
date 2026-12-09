// Last updated: 12/9/2026, 10:17:41 AM
1class Solution {
2    public int minSubArrayLen(int target, int[] nums) {
3       int s=0;
4       int c=0;
5       int l=0;
6       int m= Integer.MAX_VALUE;
7      // HashSet<Integer> set=new HashSet<>();
8       for(int r=0;r<nums.length;r++){
9     //   set.add(nums[r]);
10        s+=nums[r];
11       
12        while(s>=target){
13              m=Math.min(m,r-l+1);
14            s-=nums[l];
15            l++;
16        }
17       
18       } 
19       if(m==Integer.MAX_VALUE)
20       return 0;
21       else
22       return m;
23    }
24}