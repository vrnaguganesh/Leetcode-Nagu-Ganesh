// Last updated: 12/10/2026, 9:02:33 PM
1class Solution {
2    public List<List<String>> groupAnagrams(String[] strs) {
3        HashMap<String,List<String>> m=new HashMap<>();
4        for(String s:strs){
5            char[] ch=s.toCharArray();
6            Arrays.sort(ch);
7            String s1=new String(ch);
8            m.putIfAbsent(s1,new ArrayList<>());
9            m.get(s1).add(s);
10        }
11        return new ArrayList<>(m.values());
12    }
13}