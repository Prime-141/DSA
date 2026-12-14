import java.util.*;
class Solution {
    public boolean wordPattern(String pattern, String s) {
        HashMap<Character,String> map = new HashMap<>();
        String[] words = s.split(" ");
        if (pattern.length() != words.length)
            return false;

       for(int i=0; i<pattern.length(); i++)
       {
        char ch = pattern.charAt(i);
        String word = words[i];

        if(!map.containsKey(ch))
        {
            if(map.containsValue(word))
            {
                return false;
            }
            map.put(ch,word);
        }
        else
        {
            if(!map.get(ch).equals(word))
            {
                return false;
            }
        }
       }
       return true;

        
    }
}