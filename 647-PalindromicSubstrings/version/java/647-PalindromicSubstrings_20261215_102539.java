// Last updated: 12/15/2026, 10:25:39 AM
1class Solution {
2    public int countSubstrings(String s) {
3        String s1="";
4        String s2="";
5        int c=0;
6        for(int i=0;i<s.length();i++){
7            c=c+expand(s,i,i);
8            c=c+expand(s,i,i+1);
9            
10        }
11         return c;
12    }
13    public int expand(String s,int l,int r){
14        int i=0;
15        int j=0;
16        int c=0;
17        while(l>=0 && r<s.length()){
18            if(s.charAt(l)==s.charAt(r)){
19                i=l;
20                j=r;
21                c++;
22            }
23            else
24            break;
25            l--;
26            r++;
27        }
28        return c;
29    }
30}