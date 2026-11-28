import java.util.*;
class Solution {
    public int subarraysDivByK(int[] nums, int k) {
        HashMap<Integer,Integer> map = new HashMap<>();
        map.put(0,1);

        int n = nums.length;
        int ans=0;
        int sum=0;
        for(int i=0; i<n; i++)
        {
            sum +=nums[i];
            int r = sum%k;
            if(r<0)
            {
                r=r+k;
            }
            if(map.containsKey(r))
            {
                ans += map.get(r);
            }
            map.put(r,map.getOrDefault(r,0)+1);
        }
        return ans;
    }
}