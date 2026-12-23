// Last updated: 12/23/2026, 12:12:48 PM
1class Solution {
2    public int longestPalindrome(String s) {
3        int c=0;
4        HashMap<Character,Integer> hm=new HashMap<>();
5        int r=s.length()-1;
6        int k=1;
7       for(int i=0;i<s.length();i++){
8        char ch=s.charAt(i);
9        hm.put(ch,hm.getOrDefault(ch,0)+1);
10       }
11       for(char ch:hm.keySet()){
12        int freq=hm.get(ch);
13        if(freq%2==0)
14        c+=hm.get(ch);
15       else if(freq%2!=0){
16            if(k==1){
17                c+=hm.get(ch);
18                k--;
19            }
20            else
21            c+=hm.get(ch)-1;
22        }
23       }
24        
25         return c;
26    }
27}