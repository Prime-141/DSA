import java.util.*;
class Solution {
    public int subarraysDivByK(int[] nums, int k) {
        HashMap<Integer,Integer> map = new HashMap<>();
        int c=0;
        int n = nums.length;
        int sum=0;
        map.put(0,1);
        for(int i=0; i<n; i++)
        {
            sum+=nums[i];
            int r = sum%k;
            if(r<0)
            {
                r=r+k;
            }
            if(map.containsKey(r))
            {
                c += map.get(r);
            }
            map.put(r,map.getOrDefault(r,0)+1);
        }
        return c;
    }
}