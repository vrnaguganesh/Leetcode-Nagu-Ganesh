// Last updated: 12/2/2026, 5:02:32 PM
1class Solution {
2    public List<List<Integer>> threeSum(int[] nums) {
3        Arrays.sort(nums);
4        List<List<Integer>> res=new ArrayList<>();
5        
6        for(int k=0;k<nums.length-2;k++){
7            if(k>0 && nums[k]==nums[k-1]){
8                continue;
9            }
10            int l=k+1;
11            int r=nums.length-1;
12            while(l<r){
13            int sum=nums[l]+nums[k]+nums[r];
14            if(sum==0){
15                res.add(Arrays.asList(nums[l],nums[k],nums[r]));
16                while(l<r && nums[l]==nums[l+1]){
17                    l++;
18                }
19                while(l<r && nums[r]==nums[r-1]){
20                    r--;
21                }
22                l++;
23                r--;
24            }
25            else if(sum>0){
26                r--;
27            }
28            else
29            l++;
30        }
31        }
32        return res;
33    }
34}
35
36
37// class Solution {
38//     public List<List<Integer>> threeSum(int[] nums) {
39//         Arrays.sort(nums);
40//         List<List<Integer>> res=new ArrayList<>();
41//         for(int i=0;i<nums.length-2;i++){
42//             if(i>0 && nums[i]==nums[i-1]){
43//                 continue;
44//             }
45//             int j=i+1;
46//             int k=nums.length-1;
47//             while(j<k){
48//                 int s=nums[i]+nums[j]+nums[k];
49//                 if(s==0){
50//                     res.add(Arrays.asList(nums[i],nums[j],nums[k]));
51//                     while(j<k && nums[j]==nums[j+1]){
52//                         j++;
53//                     }
54//                     while(j<k && nums[k]==nums[k-1]){
55//                         k--;
56//                     }
57//                     j++;
58//                     k--;
59//                 }
60//                 else if(s>0){
61//                     k--;
62//                 }
63//                 else
64//                 j++;
65//             }
66//         }
67//        return res;
68//     }
69// }