// Last updated: 12/15/2026, 9:34:30 AM
1class Solution {
2    public String longestPalindrome(String s) {
3        String s1="";
4        String s2="";
5        String ans="";
6        for(int i=0;i<s.length();i++){
7            char ch=s.charAt(i);
8            s1=expand(s,i,i);   //odd length
9            s2=expand(s,i,i+1);  //even length
10            if(s1.length()> ans.length()){
11                ans=s1;
12            }
13             if(s2.length()> ans.length()){
14                ans=s2;
15            }
16        }
17        return ans;
18    }
19    public String expand(String s,int l,int r){
20        int i=0;
21        int j=0;
22        while(l>=0 && r<s.length()){
23            if(s.charAt(l) == s.charAt(r)){
24                i=l;
25                j=r;
26            }
27            else
28            break;
29            l--;
30            r++;
31        }
32        return s.substring(i,j+1);
33    }
34}