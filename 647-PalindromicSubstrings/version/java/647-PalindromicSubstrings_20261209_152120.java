// Last updated: 12/9/2026, 3:21:20 PM
1class Solution {
2    public boolean pal(String s,int l,int r){
3        while(l<=r){
4            if(s.charAt(l)!=s.charAt(r)){
5                return false;
6            }
7            l++;
8            r--;
9        }
10        return true;
11    }
12    public int countSubstrings(String s) {
13        int c=0;
14        int m=0;
15        for(int i=0;i<s.length();i++){
16            for(int j=i;j<s.length();j++){
17                if(pal(s,i,j)==true){
18                    c++;
19                }
20                
21            }
22        }
23        return c;
24    }
25}