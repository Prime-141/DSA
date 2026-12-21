import java.util.*;
class Solution {
    public boolean isSubsequence(String s, String t) {
      /*  HashMap<Character,Integer> map = new HashMap<>();

        for(int i=0; i<t.length(); i++)
        {
            char ch = t.charAt(i);

            map.put(ch,map.getOrDefault(ch,0)+1);
        }

        for(int i=1; i<s.length(); i++)
        {
            char ch = s.charAt(i);
            char ch2 = s.charAt(i-1);

            if(!map.containsKey(ch))
            {
                return false;
            }
        }
        return true; */

        int n1 = s.length();
        int n2 = t.length();

        int i=0,j=0;
        int c=0;
        while(i<n1 && j<n2)
        {
            char ch1 = s.charAt(i);
            char ch2 = t.charAt(j);

            if(ch1 == ch2)
            {
                i++;
                j++;
                c++;
            }
            else if(ch1 != ch2)
            {
                j++;
            }

        }
        if(c!=n1)
        {
            return false;
        }
        return true;
    }
}