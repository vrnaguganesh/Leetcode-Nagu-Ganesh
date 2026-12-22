// Last updated: 12/22/2026, 8:59:05 PM
1class Solution {
2    public int totalFruit(int[] f) {
3        HashMap<Integer,Integer> m=new HashMap<>();
4        int l=0;
5        int c=0;
6        int p=0;
7        for(int r=0;r<f.length;r++){
8            m.put(f[r],m.getOrDefault(f[r],0)+1);
9            while(m.size()>2){
10                
11                m.put(f[l],m.get(f[l])-1);
12                if(m.get(f[l])==0){
13                    m.remove(f[l]);
14                }
15                l++;    
16            }  
17            c=r-l+1;
18            p=Math.max(p,c);
19        }
20        return p;
21    }
22}