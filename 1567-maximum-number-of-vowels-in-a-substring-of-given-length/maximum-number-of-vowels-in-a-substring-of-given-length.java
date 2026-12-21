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

        int v=0;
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
        return maxVowel;
    }
}