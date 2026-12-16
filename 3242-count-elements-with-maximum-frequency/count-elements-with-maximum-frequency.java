import java.util.*;
class Solution {
    public int maxFrequencyElements(int[] nums) {
        HashMap<Integer,Integer> map = new HashMap<>();

        for(int num : nums)
        {
            map.put(num,map.getOrDefault(num,0)+1);
        }

        int max = 0;
        for(Integer key : map.keySet())
        {
            if(max<map.get(key))
            {
                max = map.get(key);
            }
        }
        int c=0;
        for(Integer key : map.keySet())
        {
            if(map.get(key)==max)
            {
                c += map.get(key);
            }
        }
        return c;
    }
}