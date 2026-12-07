// Last updated: 12/7/2026, 8:58:45 PM
1class Solution {
2    public int trap(int[] height) {
3        int l=0;
4        int r=height.length-1;
5        int lm=height[l];
6        int rm=height[r];
7        int w=0;
8        while(l<r){
9            if(lm<rm){
10                l++;
11                lm=Math.max(lm,height[l]);
12                w+=lm-height[l];
13            }
14            else{
15                r--;
16                rm=Math.max(rm,height[r]);
17                w+=rm-height[r];
18            }
19        }
20        return w;
21    }
22}