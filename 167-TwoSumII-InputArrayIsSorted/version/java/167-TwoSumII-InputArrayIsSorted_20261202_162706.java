// Last updated: 12/2/2026, 4:27:06 PM
1class Solution {
2    public int[] twoSum(int[] nums, int target) {
3        HashMap<Integer,Integer> m=new HashMap<>();
4        for(int i=0;i<nums.length;i++){
5            int s=target-nums[i];
6            if(m.containsKey(s)){
7                return new int[]{m.get(s)+1,i+1};
8            }
9            else
10            m.put(nums[i],i);
11        }
12        return new int[]{-1,-1};
13    }
14}