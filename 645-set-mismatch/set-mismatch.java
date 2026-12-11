import java.util.*;
class Solution {
    public int[] findErrorNums(int[] nums) {
        int n = nums.length;
        HashMap<Integer,Integer> map = new HashMap<>();

        for(int num : nums)
        {
            map.put(num,map.getOrDefault(num,0)+1);
        }

        int dup = -1;

        for(Integer key : map.keySet())
        {
            if(map.get(key)>1)
            {
                dup = key;
            }
        }
        int nSum = (n*(n+1))/2;
        HashSet<Integer> set = new HashSet<>();
        for(int num : nums)
        {
            set.add(num);
        }
        int sum = 0;
        for(int num : set)
        {
            sum += num;
        }
        int missingNo = nSum - sum;

        int result[] = new int[2];
        result[0] = dup;
        result[1] = missingNo;
        return result;
    }
 }