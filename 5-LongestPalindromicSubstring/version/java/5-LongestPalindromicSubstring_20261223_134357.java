// Last updated: 12/23/2026, 1:43:57 PM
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
12    public String longestPalindrome(String s) {
13        String res="";
14        for(int i=0;i<s.length();i++){
15            for(int j=i;j<s.length();j++){
16                if(pal(s,i,j)==true){
17                    if(j-i+1 > res.length()){
18                        res=s.substring(i,j+1);
19                    }
20                }
21            }
22        }
23        return res;
24    }
25}