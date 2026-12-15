import java.util.*;
class Solution {
    public List<Integer> findAnagrams(String s, String p) {
        HashMap<Character,Integer> map1 = new HashMap<>();
        HashMap<Character,Integer> map2 = new HashMap<>();
        List<Integer> ans = new ArrayList<>();

        int n = s.length();
        int m = p.length();
        if(m>n) return ans;
        for(int i=0; i<m; i++)
        {
            char ch = p.charAt(i);
            map2.put(ch,map2.getOrDefault(ch,0)+1);
        }
        
        for(int i=0; i<m; i++)
        {
            char ch = s.charAt(i);
            map1.put(ch,map1.getOrDefault(ch,0)+1);
        }
        
        if(map1.equals(map2))
        {
            ans.add(0);
        }
        for(int i=0; i<n-m; i++)
        {
            char out = s.charAt(i);
            map1.put(out,map1.get(out)-1);
            if(map1.get(out)==0)
            {
                map1.remove(out);
            }
            char ne = s.charAt(i+m);

            map1.put(ne,map1.getOrDefault(ne,0)+1);

            if(map1.equals(map2))
            {
                ans.add(i+1);
            }
        }
        return ans;
    }
}