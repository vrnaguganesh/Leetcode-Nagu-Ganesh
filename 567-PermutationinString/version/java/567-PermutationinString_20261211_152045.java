// Last updated: 12/11/2026, 3:20:45 PM
1class Solution {
2    public boolean checkInclusion(String s1, String s2) {
3        HashMap<Character, Integer> m=new HashMap<>();
4        for(int i=0;i<s1.length();i++){
5            char ch=s1.charAt(i);
6            m.put(ch,m.getOrDefault(ch,0)+1);
7        }
8        int l=0;
9        HashMap<Character, Integer> sm=new HashMap<>();
10        for(int r=0;r<s2.length();r++){
11            char c=s2.charAt(r);
12           sm.put(c,sm.getOrDefault(c,0)+1);
13           while(r-l+1 >s1.length()){
14            sm.put(s2.charAt(l),sm.get(s2.charAt(l))-1);
15            if(sm.get(s2.charAt(l))==0){
16                sm.remove(s2.charAt(l));
17               
18            }
19            l++;
20           }
21           if(m.equals(sm)){
22            return true;
23           }
24        }
25        return false;
26    }
27}