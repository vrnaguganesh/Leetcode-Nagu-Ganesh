// Last updated: 12/25/2026, 5:18:58 PM
1class Solution {
2    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
3        if(nums1.length>nums2.length){
4            // int t=nums1;
5            // nums1=nums2;
6            // nums2=t;
7            return findMedianSortedArrays(nums2,nums1);
8        }
9        int m=nums1.length;
10        int n=nums2.length;
11        int l=0;
12        int h=m;
13        while(l<=h){
14            int i=(l+h)/2;
15            int j=((m+n+1)/2)-i;
16            int l1= (i>0) ? nums1[i-1] : Integer.MIN_VALUE;
17            int r1= (i<m) ? nums1[i] : Integer.MAX_VALUE;
18            int l2= (j>0) ? nums2[j-1] : Integer.MIN_VALUE;
19            int r2= (j<n) ? nums2[j] : Integer.MAX_VALUE;
20
21            if(l1<=r2 && l2<=r1){
22                if((m+n)%2==0){
23                    return (Math.max(l1,l2)+Math.min(r1,r2)) / 2.0;
24                }
25                return Math.max(l1,l2);
26            }
27            else if(l1 > r2){
28                h=i-1;
29            }
30            else
31            l=i+1;
32        }
33        return 0.0;
34    }
35}