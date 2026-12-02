// Last updated: 12/2/2026, 5:29:02 PM
1class Solution {
2    public void sortColors(int[] nums) {
3        // int l=0;
4        // int r=nums.length-1;
5        // int m=0;
6        // while(m<=r){
7        //     if(nums[m]==0){
8        //         int t=nums[l];
9        //         nums[l]=nums[m];
10        //         nums[m]=t;
11        //         l++;
12        //         m++;
13        //     }
14        //     else if(nums[m]==1){
15        //         m++;
16        //     }
17        //     else{
18        //         int y=nums[m];
19        //         nums[m]=nums[r];
20        //         nums[r]=y;
21        //         r--;
22        //     }
23        // }
24        // System.out.print(Arrays.toString(nums));
25        int z=0;
26        int o=0;
27        int s=0;
28        for(int i=0;i<nums.length;i++){
29            if(nums[i]==0) z++;
30            else if(nums[i]==1) o++;
31            else s++;
32        }
33        int i=0;
34        while(z>0){
35            nums[i]=0;
36            i++;
37            z--;
38        }
39        while(o>0){
40            nums[i]=1;
41            i++;
42            o--;
43        }
44        while(s>0){
45            nums[i]=2;
46            i++;
47            s--;
48        }
49        System.out.print(Arrays.toString(nums));
50    }
51}