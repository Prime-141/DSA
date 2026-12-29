import java.util.*;
class Solution {
    public int lengthOfLongestSubstring(String s) {
        HashMap<Character,Integer> map = new HashMap<>();

        int n = s.length();

        int l=0;
        int ans=0;
        int i=0,j=0;
        while(j<n)
        {
            char ch = s.charAt(j);

            while(map.containsKey(ch))
            {
                char leftChar = s.charAt(i);
                map.put(leftChar,map.get(leftChar)-1);
                if(map.get(leftChar)==0)
                {
                    map.remove(leftChar);
                }
                i++;
            }


            map.put(ch, map.getOrDefault(ch, 0) + 1);

            ans = Math.max(ans,(j-i)+1);
            j++;
        }
        return ans;
    }
}