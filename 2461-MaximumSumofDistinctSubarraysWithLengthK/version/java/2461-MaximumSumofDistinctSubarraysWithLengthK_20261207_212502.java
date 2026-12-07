// Last updated: 12/7/2026, 9:25:02 PM
1class Solution {
2    public long maximumSubarraySum(int[] nums, int k) {
3        HashMap<Integer,Integer> m=new HashMap<>();
4        int l=0;
5        long ms=0;
6        long s=0;
7        for(int i=0;i<nums.length;i++){
8            s+=nums[i];
9        if(m.containsKey(nums[i])){
10            m.put(nums[i],m.get(nums[i])+1);
11        }
12        else
13        m.put(nums[i],1);
14        while(i-l+1 >k){
15            s-=nums[l];
16            m.put(nums[l],m.get(nums[l])-1);
17            if(m.get(nums[l])==0){
18                m.remove(nums[l]);
19            }
20            l++;
21        }
22        if(m.size()==k && i-l+1==k){
23            ms=Math.max(s,ms);
24        }
25
26        }
27        return ms;
28    }
29}