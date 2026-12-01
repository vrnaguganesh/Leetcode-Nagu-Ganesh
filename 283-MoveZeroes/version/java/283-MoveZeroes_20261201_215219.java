// Last updated: 12/1/2026, 9:52:19 PM
1class Solution {
2    public void moveZeroes(int[] nums) {
3        int j=0;
4        for(int i=0;i<nums.length;i++){
5            if(nums[i]!=0){
6                nums[j]=nums[i];
7                j++;
8            }
9        }
10        while(j<nums.length){
11            nums[j]=0;
12            j++;
13        }
14        System.out.print(nums.toString());
15    }
16}