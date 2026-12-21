// Last updated: 12/21/2026, 9:30:02 AM
1class Solution {
2    public int add(int nums[] ,int k){
3        int l=0;
4        int c=0;
5        HashMap<Integer,Integer> m=new HashMap<>();
6        for(int r=0;r<nums.length;r++){
7            if(m.containsKey(nums[r])){
8                m.put(nums[r],m.get(nums[r])+1);
9            }
10            else
11            m.put(nums[r],1);
12            while(m.size()>k && l<=r){
13                m.put(nums[l],m.get(nums[l])-1);
14                if(m.get(nums[l])==0){
15                    m.remove(nums[l]);
16                   
17                }
18                 l++;
19            }
20            c+=r-l+1;
21        }
22        return c;
23    }
24    public int subarraysWithKDistinct(int[] nums, int k) {
25        return add( nums ,k) -add( nums , k-1);
26    }
27}