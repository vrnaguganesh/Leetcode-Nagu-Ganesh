// Last updated: 12/9/2026, 8:53:20 PM
1class Solution {
2    public int numSubarrayProductLessThanK(int[] nums, int k) {
3        int l=0;
4        int c=0;
5        int p=1;
6        if(k<=1)
7        return 0;
8       // HashSet<Integer> set=new HashSet<>();
9        for(int r=0;r<nums.length;r++){
10            p=p*nums[r];
11            while(p>=k){
12                p=p/nums[l];
13                l++;
14            }
15            c+=r-l+1;
16        }
17        return c;
18    }
19}