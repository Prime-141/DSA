import java.util.*;
class Solution {
    public boolean isVowel(char ch)
    {
        return "aeiouAEIOU".indexOf(ch) !=-1;
    }
    public int maxVowels(String s, int k) {
        int n = s.length();
        int maxVowel = 0;
        HashMap<Character,Integer> map = new HashMap<>();

      /*  int v=0;
        for(int i=0; i<k; i++)
        {
            char ch = s.charAt(i);
            if(isVowel(ch))
            {
                v++;
            }
        }
        maxVowel = Math.max(v,maxVowel);


        for(int i=k; i<n; i++)
        {
            if(isVowel(s.charAt(i-k))) v--;
            if(isVowel(s.charAt(i))) v++;
            
            maxVowel = Math.max(v,maxVowel);
        }
        return maxVowel; */

        //Using hashmap

        for(int i=0; i<k; i++)
        {
            char ch = s.charAt(i);
            if(isVowel(ch))
            {
                map.put(ch,map.getOrDefault(ch,0)+1);
            }
        }
        int v=0;
        for(int count : map.values())
        {
            v += count;
        }
        maxVowel = Math.max(v,maxVowel);

        for(int i=k; i<n; i++)
        {
            char remove = s.charAt(i-k);
            if(isVowel(remove))
            {
                map.put(remove,map.get(remove)-1);
                v--;
                if(map.get(remove)==0)
             {
                map.remove(remove);
                    }
            }
            

            char ch = s.charAt(i);

            if(isVowel(ch))
            {
                map.put(ch,map.getOrDefault(ch,0)+1);
                v++;
            }
            maxVowel = Math.max(v,maxVowel);
        }
        return maxVowel;
    }
}