import java.util.*;
class Solution {
    public int totalFruit(int[] fruits) {
        int n = fruits.length;
        HashMap<Integer,Integer> map = new HashMap<>();

        int i=0,j=0;
        int count=0;

        while(j<n)
        {
            int fruit = fruits[j];
            map.put(fruit,map.getOrDefault(fruit,0)+1);
            
            if(map.size()>2)
            {
                int prevfruit = fruits[i];
                map.put(prevfruit,map.get(prevfruit)-1);
                if(map.get(prevfruit)==0)
                {
                    map.remove(prevfruit);
                    
                }
                i++;
            }
            else
            {
                count = Math.max(count,j-i+1);
                
            }
            j++;
        }
        return count;
    }
}