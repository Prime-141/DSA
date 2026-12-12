import java.util.*;
class Solution {
    public List<Integer> findDisappearedNumbers(int[] nums) {
        int n = nums.length;

        HashMap<Integer,Integer> map = new HashMap<>();

        for(int num : nums)
        {
            map.put(num,map.getOrDefault(num,0)+1);
        }
        for(int i=1; i<=n; i++)
        {
            map.put(i,map.getOrDefault(i,0)+1);
        }
        List<Integer> result = new ArrayList<>();

        for(Integer key : map.keySet())
        {
            if(map.get(key)==1)
            {

                result.add(key);
            }
        }
        return result; 
        
    }
}